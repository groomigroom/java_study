```
history 로그는 리눅스(Linux)나 유닉스(Unix) 계열 시스템에서 사용자가 
터미널(셸)에 입력해 실행한 명령어들의 이력을 기록해 둔 로그를 말합니다. 
[1] (https://wikidocs.net/389004), [2] (https://m.blog.naver.com/on21life/221473051436), [3] (https://cafe24.zendesk.com/hc/ko/articles/8936688918425-LINUX-history-%EB%A1%9C%EA%B7%B8-%EC%8B%9C%EA%B0%84-%EC%A0%95%EB%B3%B4-%ED%8F%AC%ED%95%A8%ED%95%98%EC%97%AC-%EB%85%B8%EC%B6%9C%ED%95%98%EA%B8%B0)

주로 Rocky Linux를 포함한 리눅스 환경에서 작업 내역을 확인하거나 보안 감사를 할 때 사용됩니다. 
[1] (https://www.incodom.kr/Linux/%EA%B8%B0%EB%B3%B8%EB%AA%85%EB%A0%B9%EC%96%B4/History), [2] (https://404notonc.tistory.com/56)
```
# 주요 특징 및 저장 방식
```
• 저장 위치. 각 사용자의 홈 디렉터리 아래에 숨김 파일 형태로 저장됩니다. 기본 셸인 Bash를 사용한다면 ~/.bash_history 파일에 기록됩니다.
• 기록 시점. 터미널에서 입력한 명령어는 우선 메모리에 임시 저장되었다가, 사용자가 로그아웃하거나 터미널 세션을 정상 종료할 때 
.bash_history 파일에 최종적으로 기록됩니다.
• 확인 방법. 터미널에 history 명령어를 입력하거나 cat ~/.bash_history 명령어로 파일 내용을 직접 조회할 수 있습니다. 
[1] (https://bono915.tistory.com/entry/Linux-histroy-%EC%86%8C%EA%B0%9C-%EB%B0%8F-%EC%82%AC%EC%9A%A9%EB%B2%95), [2] (https://www.devkuma.com/docs/linux/history/), [3] (https://m.blog.naver.com/on21life/221473051436), [4] (https://wikidocs.net/389004)
```
# 자주 쓰이는 활용법
```
• 이전 명령어 재실행. history 목록에 출력된 번호 앞에 느낌표(!)를 붙여 입력하면(예: !105) 해당 번호의 명령어가 즉시 다시 실행됩니다.
• 명령어 검색. history | grep 검색어 형태로 과거에 입력했던 특정 명령어나 옵션을 빠르게 찾을 수 있습니다.
• 실행 시간 기록. 기본 설정에서는 명령어 목록만 보이지만, /etc/profile에 export HISTTIMEFORMAT="%Y-%m-%d %H:%M:%S " 
설정을 추가하면 각 명령어를 언제 실행했는지 시간까지 함께 남길 수 있습니다.
• 기록 삭제. history -c 명령어를 사용하면 현재 메모리에 올라온 명령어 이력을 지울 수 있습니다. 
[1] (https://cafe24.zendesk.com/hc/ko/articles/8936688918425-LINUX-history-%EB%A1%9C%EA%B7%B8-%EC%8B%9C%EA%B0%84-%EC%A0%95%EB%B3%B4-%ED%8F%AC%ED%95%A8%ED%95%98%EC%97%AC-%EB%85%B8%EC%B6%9C%ED%95%98%EA%B8%B0), [2] (https://www.devkuma.com/docs/linux/history/)
혹시 특정 환경에서의 활용이 필요하신가요? 알려주시면 그에 맞춰 더 자세히 안내해 드릴 수 있습니다.
• Rocky Linux 등 서버의 명령어 감사 및 보안 설정 방법
• 실행 시간(타임스탬프)을 영구적으로 남기는 상세 설정법
• 리눅스가 아닌 데이터베이스(MySQL 등)나 다른 프로그램의 히스토리 로그
```
