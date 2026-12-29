```
java.util.StringTokenizer는 문자열을 지정한 구분자(delimiter) 기준으로 잘라 토큰(token)
  단위로 꺼내 쓰는 클래스예요. BufferedReader로 한 줄을 읽은 뒤 공백이나 쉼표 등으로 빠르게 쪼갤 때 자주 쓰죠.
  [1] (https://reakwon.tistory.com/90), [2] (https://sookr5416.tistory.com/157), [3] (https://hianna.tistory.com/1013)
```
       
# 주요 생성자
```
• new StringTokenizer(str) — 기본 구분자인 공백(스페이스, 탭, 줄바꿈 등) 기준으로 분리
• new StringTokenizer(str, delim) — 지정한 구분자 문자열 기준으로 분리
• new StringTokenizer(str, delim, returnDelims) — true면 구분자 자체도 토큰으로 반환
  [1] (https://reakwon.tistory.com/90), [2] (https://hianna.tistory.com/1013)
```

# 자주 쓰는 메서드
```
• hasMoreTokens() — 꺼낼 토큰이 남았는지 확인 (boolean)
• nextToken() — 다음 토큰을 String으로 반환
• countTokens() — 현재 남아 있는 토큰 개수 반환 
  [1] (https://reakwon.tistory.com/90), [2] (https://hianna.tistory.com/1013)
```
```java
import java.util.StringTokenizer;

StringTokenizer st = new StringTokenizer("10, 20, 30", ", ");
while (st.hasMoreTokens()) {
    String token = st.nextToken();
}
```

# String.split()과의 차이 및 주의점
```
• 정규식 미지원: StringTokenizer는 문자 단위 구분자만 다루고 정규표현식을 쓰지 못해요.
• 빈 토큰 무시: 연속된 구분자 사이의 빈 문자열을 토큰으로 만들지 않아요.
• 레거시 성격: 호환성을 위해 남아 있는 구버전 클래스라, 복잡한 규칙이나 배열이 필요하면 
  String.split()이나 java.util.regex 쪽을 쓰는 게 일반적이에요. 
  자세한 예시는 Java StringTokenizer 주요 메소드 정리와 활용 예제나 StringTokenizer를 
  이용해 문자열을 쪼개보자에서 확인할 수 있어요. 
  [1] (https://codegym.cc/ko/groups/posts/ko.1070.java-stringtokenizer), 
[2] (https://www.youtube.com/watch?v=ah5bVEJpQ38), 
     [3] (https://onlyfor-me-blog.tistory.com/477), [4] (https://reakwon.tistory.com/90), [5] (https://hianna.tistory.com/1013)
원하시는 방향에 맞춰 더 자세히 정리해 드릴게요:
코딩테스트 입력 파싱 패턴(BufferedReader 조합)split()과의 성능·동작 차이 비교구분자 포함/다중 구분자 처리 예시
```
