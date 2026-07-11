# 안녕하세요. 장준혁입니다.

- 리드미는 AI 돌려가 작성했습니다,, 패키지만 있으면 안 올라가서 빈패키지에 .gitkeep 파일을 넣어 놨고 코드가 있는 패키지는 config, entity, enums, 정도 입니다.

- 일부러 다같이 회의 하고 수정 할 여지를 주기 위해  @Column의 length같은 것 들을 작성하지 않았고 메서드, 필드, 변수명 역시 명확하지 않습니다,, 

- 브랜치는 깃 사용하는거 연습하려고 시험삼아 만들어 봤고 브랜치 보호 규칙도 추가 해봤습니다.

- 브랜치 보호(운영?) 규칙(Branch Rules)은 아래 경로에서 직접 확인할 수 있습니다.

```text
Repository
└── Settings
    └── Rules
        └── Rulesets
```
## 프로젝트 구조

```text
com.example.commercebackoffice
├── common
│   ├── config        # 세션, JPA Auditing 등 공통 설정
│   ├── entity        # BaseEntity
│   ├── exception     # 공통 예외 처리
│   ├── response      # 공통 응답
│   └── validation    # 공통 검증
│
└── domain
    ├── admin
    │   ├── auth          # 회원가입, 로그인, 로그아웃, 비밀번호 변경
    │   ├── approval      # 관리자 승인/거절
    │   ├── manage        # 관리자 조회, 수정, 역할 변경, 상태 변경, 삭제
    │   ├── entity
    │   ├── enums
    │   └── repository
    │
    ├── customer
    │   ├── controller
    │   ├── dto
    │   ├── entity
    │   ├── enums
    │   ├── repository
    │   └── service
    │
    ├── product
    │   ├── controller
    │   ├── dto
    │   ├── entity
    │   ├── enums
    │   ├── repository
    │   └── service
    │
    └── order
        ├── controller
        ├── dto
        ├── entity
        ├── enums
        ├── repository
        └── service
```

---

# Git Branch Strategy

## 브랜치 구조

```text
main
└── develop
    ├── feature/customer
    ├── feature/product
    ├── feature/order
    ├── feature/admin-auth
    ├── feature/admin-approval
    └── feature/admin-manage
```

## 브랜치 운영 규칙

- `main`은 최종 제출(배포) 가능한 안정 버전만 관리합니다.
- 모든 기능 개발은 `develop` 브랜치에서 시작합니다.
- 기능 개발은 `feature/*` 브랜치를 생성하여 진행합니다.
- 기능 완료 후 Pull Request를 통해 `develop`으로 병합합니다.
- 충분한 테스트 후 `develop`을 `main`으로 Pull Request 하여 병합합니다.
- `main` 브랜치에는 직접 Push 또는 직접 작업하지 않습니다.

---

# 기능 담당

| 브랜치 | 담당 기능 |
|--------|-----------|
| `feature/admin-auth` | 관리자 회원가입 신청, 로그인, 로그아웃, 비밀번호 변경 |
| `feature/admin-approval` | 승인 대기 관리자 승인 및 거절 |
| `feature/admin-manage` | 관리자 목록 조회, 상세 조회, 정보 수정, 역할 변경, 상태 변경, 삭제 |
| `feature/customer` | 고객 CRUD, 상태 변경, 삭제 |
| `feature/product` | 상품 CRUD, 재고 변경,재고 차감 및 복구?? |
| `feature/order` | 주문 생성, 조회, 상태 변경, 취소, 재고 차감 및 복구? |

---

# Admin 기능 분담

관리자(Admin) 기능은 충돌을 최소화하기 위해 아래와 같이 역할을 분리합니다.

### admin-auth

- 회원가입 신청
- 로그인
- 로그아웃
- 비밀번호 변경

### admin-approval

- 승인 대기(PENDING) 관리자 조회
- 관리자 승인
- 관리자 거절

### admin-manage

- 관리자 목록 조회
- 관리자 상세 조회
- 관리자 정보 수정
- 관리자 역할 변경
- 관리자 상태 변경
- 관리자 삭제


---

# 협업 규칙

공통 코드는 여러 사람이 동시에 수정하면 충돌이 발생하기 쉽습니다.

다음 항목은 담당자를 지정하여 먼저 `develop` 브랜치에 병합한 후 기능 개발을 시작합니다.

- Admin Entity
- Admin Enum
- Repository
- BaseEntity
- 공통 Exception
- 공통 Response
- 공통 Config

---

# Commit Convention

```text
feat:     새로운 기능 추가
fix:      버그 수정
refactor: 코드 리팩토링
docs:     문서 수정
test:     테스트 코드 작성 및 수정
chore:    빌드 및 설정 변경
style:    코드 스타일 수정 (기능 변경 없음)
```

### 예시

```text
feat: 관리자 로그인 API 구현
fix: 주문 조회 오류 수정
refactor: ProductService 리팩토링
docs: README 브랜치 전략 추가
```
