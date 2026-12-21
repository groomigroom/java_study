```
secure 로그는 주로 RHEL·CentOS·Rocky Linux 같은 레드햇 계열 리눅스에서 사용자 인증, 
접속 시도, 권한 상승 등 보안 관련 기록을 남기는 로그 파일로, 기본 경로는 /var/log/secure입니다. 
우분투·데비안 계열에는 보통 이 파일 대신 /var/log/auth.log가 쓰입니다. 
[1] (https://help.cafe24.com/faq/server-hosting/introduce/linux-setup-management/linux-log-types), [2] (https://feccle.tistory.com/419), [3] (https://www.youtube.com/watch?v=-1d-BhrEUqw)
```
# 주로 기록되는 내용
```
• SSH·Telnet 접속 기록: 로그인·로그아웃 성공/실패, 존재하지 않는 계정 시도(Invalid user)
• 권한 상승·전환: sudo 명령 실행 내역, su로 계정 전환 시도
• 인증·세션 처리: PAM 모듈 인증 결과, 세션 시작/종료(session opened, authentication failure)
• 계정·비밀번호 변경: passwd 변경 성공/실패 기록 
[1] (https://help.cafe24.com/faq/server-hosting/introduce/linux-setup-management/linux-log-types), [2] (https://feccle.tistory.com/419)
자세한 분석 패턴은 리눅스 보안 로그(/var/log/secure) 정리에서 확인할 수 있습니다. [1] (https://feccle.tistory.com/419)
```
# 자주 쓰는 확인·분석 예시
```
• 실시간 감시: sudo tail -f /var/log/secure
• 인증 실패·무차별 대입 흔적 찾기: sudo grep -iE "failed|invalid" /var/log/secure
• 특정 IP 추적: sudo grep "203.0.113.10" /var/log/secure
```
# 참고로 알아둘 점
```
• 로그 로테이션: 용량·기간 관리로 오래된 기록은 압축/분리되므로, 과거 시점을 볼 땐 회전된 파일이나 journalctl 쪽도 함께 확인해야 할 수 있습니다.
• 다른 뜻: 암호학·컴플라이언스 문맥에서는 로그 위변조 방지를 위한 알고리즘/개념인 SecureLog 위키백과 문서를 가리키기도 합니다. 
[1] (https://translate.google.com/translate?u=https://en.wikipedia.org/wiki/SecureLog&hl=ko&sl=en&tl=ko&client=sge), [2] (https://help.cafe24.com/faq/server-hosting/introduce/linux-setup-management/linux-log-types)
특정 로그 한 줄의 의미를 해석하거나, Rocky Linux 환경에서 권한/확인 방법이 궁금하시면 해당 로그나 상황을 알려주세요.
```
