자바에서 List는 인터페이스(Interface)이고, ArrayList는 이를 구현한 구체적인 클래스(Class)입니다.
쉽게 비유하자면 List는 "운전면허증(규격/설계도)"이고, ArrayList는 "소나타(실제 굴러가는 자동차)"라고 볼 수 있습니다.
------------------------------
## 📊 List와 ArrayList의 주요 차이점

| 구분 | List (인터페이스) | ArrayList (구체 클래스) |
|---|---|---|
| 정의 | 구조에 대한 행동(메서드)만 정의한 규격 | List 규격을 바탕으로 실제 데이터 구조를 구현한 클래스 |
| 인스턴스 생성 | ❌ new List()로 객체 생성 불가능 | ⭕ new ArrayList()로 객체 생성 가능 |
| 내부 구조 | 내부 구조를 가질 수 없음 | 내부적으로 동적 배열(Array) 구조를 사용함 |
| 대체 가능성 | LinkedList, Vector 등으로 유연하게 교체 가능 | ArrayList 고유의 기능 및 특징에 종속됨 |

------------------------------
## 💡 실무에서 코드를 작성하는 정석 방법
자바에서는 선언할 때 인터페이스 타입(List)을 사용하고, 객체를 생성할 때 구체 클래스(ArrayList)를 대입하는 방식을 권장합니다.

// ⭕ 올바르고 권장되는 선언 방식
List<String> list = new ArrayList<>();

## 이렇게 작성하는 이유 (다형성의 장점)
만약 데이터가 빈번하게 추가/삭제되어 성능 향상을 위해 ArrayList 대신 LinkedList로 구조를 바꿔야 하는 상황이 오면, 우측의 생성자 코드만 바꾸면 되기 때문입니다.

// 좌측의 선언부가 List이기 때문에, 우측만 LinkedList로 바꿔도 나머지 소스코드를 수정할 필요가 없습니다.
List<String> list = new LinkedList<>(); 

반면 ArrayList<String> list = new ArrayList<>(); 형태로 선언해 버리면, 나중에 구조를 바꿀 때 좌측의 선언부와 이 변수를 받아 쓰던 다른 메서드들의 파라미터까지 전부 수정해야 하는 번거로움이 생깁니다.
------------------------------
현재 개발 중인 프로젝트에서 데이터의 삽입/삭제가 빈번한가요, 아니면 단순히 데이터를 조회(읽기)하는 작업이 대부분인가요? 상황에 맞는 가장 효율적인 List 구현체(ArrayList vs LinkedList)를 추천해 드릴 수 있습니다.

# add는

----------------------
새로운 요소를 뒤에 추가하는 거

-------------------------

# 자바 List 사용법 빈 List 만든 후에 객체들을 하나씩 List에 담는 법?

```
자바에서 빈 List를 생성한 후 객체를 하나씩 담으려면 new ArrayList<>()로 리스트를 초기화하고 .add() 메서드를 사용하면 됩니다.

1. 기본 사용법 (문자열이나 기본 객체 담기)

List는 인터페이스이므로 실제 구현체인 ArrayList로 객체를 생성해야 합니다.
java
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // 1. 빈 List 생성 (< > 안에 담을 객체의 타입을 지정)
        List<String> list = new ArrayList<>();

        // 2. .add() 메서드로 객체 하나씩 담기
        list.add("첫 번째 아이템");
        list.add("두 번째 아이템");
        list.add("세 번째 아이템");

        // 3. 확인 (출력: [첫 번째 아이템, 두 번째 아이템, 세 번째 아이템])
        System.out.println(list);
    }
}
코드를 사용할 때는 주의가 필요합니다.

2. 직접 만든 클래스(DTO, Entity 등) 객체 담기

직접 정의한 클래스의 인스턴스를 생성해서 담을 때도 방법은 동일합니다.
java
import java.util.ArrayList;
import java.util.List;

class User {
    String name;
    int age;

    User(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

public class Main {
    public static void main(String[] args) {
        // 1. User 객체를 담을 빈 List 생성
        List<User> userList = new ArrayList<>();

        // 2. 객체를 생성해서 하나씩 추가
        User user1 = new User("김철수", 25);
        userList.add(user1);

        // 변수에 담지 않고 바로 생성하면서 추가도 가능
        userList.add(new User("이영희", 28));
    }
}
코드를 사용할 때는 주의가 필요합니다.

💡 자주 쓰는 관련 메서드

• 특정 위치에 추가: list.add(0, "맨 앞 아이템"); (0번 인덱스에 삽입하고 기존 요소들은 뒤로 밀림)
• 요소 꺼내기: list.get(0); (0번 인덱스의 객체 반환)
• 개수 확인: list.size(); (담긴 객체의 총개수 반환)
• 비어있는지 확인: list.isEmpty(); (비어있으면 true 반환)
혹시 리스트를 다루면서 추가로 필요한 기능이 있으신가요?
반복문(for문, Stream)을 통해 객체를 동적으로 담는 방법담은 리스트를 정렬하거나 특정 조건으로 필터링하는 방법
알려주시면 해당 부분에 맞춘 예제 코드를 작성해 드릴 수 있습니다.
```
