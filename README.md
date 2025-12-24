# TransChat - 실시간 번역 채팅 서비스

TransChat은 **Ollama API**를 활용하여 서로 다른 언어를 사용하는 사용자들이 실시간으로 소통할 수 있게 돕는 번역 채팅 웹 애플리케이션입니다. 외국어 소통의 장벽을 낮추어 글로벌 협업을 원활하게 만드는 것을 목표로 합니다.

## 💡 서비스 아이디어

회사에서 외국인 동료와 업무적인 소통이 필요할 때, 언어 장벽으로 인해 발생하는 어려움을 AI 실시간 번역으로 해결하고자 기획되었습니다. 별도의 가입 절차 없이 방 생성과 ID 공유만으로 즉시 대화를 시작할 수 있습니다.

## 🔄 서비스 워크플로우

1. **채팅방 생성**: 사용자가 이름을 입력하고 방을 생성하면, 랜덤한 8자리 ID(영문 대문자 + 숫자)가 발급됩니다.
2. **채팅방 참여**: 상대방은 공유받은 8자리 ID를 입력하고, **자신이 사용할 언어**를 선택하여 접속합니다.
3. **실시간 번역 대화**:
   - 사용자가 메시지를 입력하면 서버로 전송됩니다.
   - 서버는 해당 방에 접속한 상대방의 설정 언어를 확인하여 **Ollama LLM**으로 번역을 수행합니다.
   - **원문과 번역문이 동시에** 상대방에게 실시간으로 전달됩니다.
   - 번역 진행 중에는 UI에서 진행 상태(Progress)를 표시하여 사용자 경험을 개선합니다.

## 🎯 주요 설계 원칙

- **사용자 편의성**: 별도의 가입 없이 방 ID만으로 즉시 소통.
- **지능형 번역**: 서버에서 수신자의 언어를 자동으로 판단하여 맞춤형 번역 제공.
- **가독성 중심**: 원문과 번역문을 병기하여 번역 오차로 인한 오해 방지.
- **상태 유지**: 브라우저 세션 또는 로컬 스토리지를 활용하여 연결 상태 관리.

## 🚀 주요 기능

- **실시간 채팅**: WebSocket을 이용한 실시간 메시지 송수신.
- **자동 번역**: Ollama LLM을 연동하여 채팅 메시지를 실시간으로 번역.
- **DDD 아키텍처**: 도메인 중심 설계로 유지보수와 확장성을 고려한 구조.
- **In-memory 처리**: 데이터베이스 없이 메모리 상에서 채팅방 및 메시지 관리.

## 🛠 기술 스택

- **Language**: Java 25
- **Framework**: Spring Boot 3.5.9
- **AI**: Spring AI (Ollama Starter)
- **Real-time**: Spring WebSocket
- **View**: Thymeleaf, HTML/JS

## 🏗 프로젝트 구조 (DDD)

프로젝트는 다음과 같은 DDD 계층 구조를 따릅니다:

- `presentation`: 사용자 인터페이스 및 API 엔드포인트 (Controller, DTO, View)
- `apps` (Application): 비즈니스 로직 흐름 제어 및 서비스 (Service, Logic, Scheduler)
- `domain`: 핵심 비즈니스 모델 및 규칙 (Entity, VO, Repository Interface)
- `infra` (Infrastructure): 외부 시스템 연동 및 기술적 구현 (Ollama API, Repository Implementation)

## 📋 사전 준비 사항

1. **Ollama 설치**: [Ollama 공식 홈페이지](https://ollama.com/)에서 OS에 맞는 버전을 설치합니다.
2. **모델 다운로드**: 번역에 사용할 모델을 다운로드합니다. (기본 설정: `gemma3n:e4b`)
   ```bash
   ollama run gemma3n:e4b
   ```

## 🏃 실행 방법

1. 저장소를 클론합니다.
2. 프로젝트 루트 디렉토리에서 다음 명령어를 실행합니다.
   ```bash
   ./gradlew bootRun
   ```
3. 브라우저에서 `http://localhost:8080`에 접속합니다.

## 📝 참고 사항

- 이 프로젝트는 학습 및 데모 목적으로 제작되었으며, 데이터베이스를 연결하지 않으므로 애플리케이션 재시작 시 데이터가 초기화됩니다.
- Ollama API 서버가 로컬(`localhost:11434`)에서 실행 중이어야 번역 기능이 작동합니다.

## 🎇 실행 스크린샷

![TransChat main-ko](main-ko.jpeg)

![TransChat main-en](main-en.jpeg)

![TransChat chat-en](chat-en.png)

![TransChat chat-jp](chat-jp.png)

![TransChat chat-ko](chat-ko.jpeg)
