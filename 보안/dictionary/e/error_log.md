```
error_log는 웹서버(예: Apache, Nginx)가 동작하거나 클라이언트 요청을
처리하는 과정에서 발생한 진단 정보, 경고, 오류 메시지를 기록하는 로그 파일입니다.
서버가 비정상 종료되거나 페이지가 제대로 뜨지 않을 때 가장 먼저 확인하는 핵심 로그예요.
[1] (https://wikidocs.net/223842), [2] (https://nginxstore.com/docs/nginx-plus/%EB%A1%9C%EA%B9%85-%EA%B5%AC%EC%84%B1/), 
[3] (https://blog.naver.com/jalppa/140006845882?viewType=pc), [4] (https://freetercoder.tistory.com/66)
```
# 주로 기록되는 내용
```
• 설정·구동 오류: 설정 파일 문법 실수, 모듈 누락, 서버 시작/종료 시 문제
• 요청 처리 실패: 권한 거부(client denied), 파일/경로 참조 문제, 프록시·백엔드 연결 실패
• 심각도별 메시지: 설정한 로그 레벨 이상(debug, info, notice, warn, error, crit, alert, emerg 등)의 기록 
[1] (https://blueyikim.tistory.com/58), [2] (https://nginxstore.com/docs/nginx-plus/%EB%A1%9C%EA%B9%85-%EA%B5%AC%EC%84%B1/), 
[3] (https://wikidocs.net/223842), [4] (https://blog.naver.com/jalppa/140006845882?viewType=pc)
```
# access_log와 뭐가 다를까?
```
• access_log (접근 로그): 누가 언제 어떤 URL을 요청했고 상태 코드·응답 크기가 어땠는지 같은 정상/전체 트래픽 기록
• error_log (에러 로그): 요청 처리나 서버 운영 중 문제가 생긴 내역 위주의 기록 
[1] (https://m.blog.naver.com/on21life/221386643269), [2] (https://wikidocs.net/223842), 
[3] (https://blog.naver.com/jalppa/140006845882?viewType=pc), [4] (https://freetercoder.tistory.com/66)
```

# 위치와 확인 팁
```
• 경로와 파일명은 서버 설정에 따라 다릅니다(Apache 계열은 error_log 또는 /var/log/apache2/error.log, 
Nginx 계열은 /var/log/nginx/error.log 형태가 흔함). 자세한 설정 방식은 NGINX 로깅 
구성 문서나 아파치 Error Log 정리 글에서 확인할 수 있습니다.
• 실시간으로 찍히는 오류를 볼 때는 tail -f로 로그 파일을 추적하는 방식이 자주 쓰입니다. 
[1] (https://wikidocs.net/223842), [2] (https://nginxstore.com/docs/nginx-plus/%EB%A1%9C%EA%B9%85-%EA%B5%AC%EC%84%B1/), 
[3] (https://blog.naver.com/jalppa/140006845882?viewType=pc), [4] (https://freetercoder.tistory.com/66), [5] (https://blueyikim.tistory.com/58)
지금 겪고 있는 웹서버 종류 (Apache, Nginx, 리버스 프록시 뒤의 WAS 등)나 로그 한 줄 예시를 알려주시면, 해당 메시지가 의미하는 원인과 점검 순서를 더 구체적으로 짚어드릴게요.
```
