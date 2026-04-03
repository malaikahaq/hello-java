//public void swap(int array[], int a, int b){
//  int temp;
//  temp = array[a];
//  array[a] = array[b];
//  array[b] = temp;
//}

void main() {
  ArrayList<PersonalInfo> persons = new ArrayList<>();
  PersonalInfo zubair = new PersonalInfo("syed zubair bukhari");
  persons.add(zubair);
  zubair.alloteId();
  zubair.name();
  for (PersonalInfo person : persons){
    System.out.println(person);
  }
  Scanner scanner = new Scanner(System.in);
  while (true){
    System.out.println("enter user's full name: ");
    String name = scanner.nextLine();
    if (name.isEmpty()){
      break;
    }
    persons.add(new PersonalInfo(name));
    for (PersonalInfo person : persons){
      System.out.println(person);
    }
  }


//  ArrayList<Person> persons = new ArrayList<>();
//
//  Person zubair = new Person("zubair");
//  persons.add(zubair);
//
//  persons.add(new Person("aon"));
//  zubair.growOlder();
//  zubair.setHeight(6);
//  zubair.isAttractive();
//  for (Person person : persons){
//    System.out.println(person);
//  }



//  Gauge g = new Gauge();
//
//  while(!g.full()) {
//    System.out.println("Not full! Value: " + g.value());
//    g.increase();
//  }
//
//  System.out.println("Full! Value: " + g.value());
//  g.decrease();
//  System.out.println("Not full! Value: " + g.value());



  //  Whistle duckWhistle = new Whistle("quack quack");
//  duckWhistle.sound();

//  System.out.println("enter a string");
//Scanner scanner = new Scanner(System.in);
//String text = scanner.nextLine();
//if (text.isEmpty()){
//  return;
//}
//else{
//  String pieces[] = text.split(" ");
//  for (int i = 0; i < pieces.length; i++) {
//    if (pieces[i].contains("av")) {
//      System.out.println(pieces[i]);
//    }
//  }
//}
//  String text = "abra cad abra";
//  System.out.println(text);
//  String[] pieces = text.split(" ");
//  System.out.println(pieces[0]);
//  System.out.println(pieces[1]);
//  System.out.println(pieces[2]);
//
//  System.out.println();
//
//  for (int i = 0; i < pieces.length; i++) {
//    System.out.println(pieces[i]);
//  }
//  Scanner scanner = new Scanner(System.in);
//  int [] numbers = new int[5];
//  numbers[0] = 10;
//  numbers[1] = 9;
//  numbers[2] = 8;
//  numbers[3] = 7;
//  numbers[4] = 6;
//
//  System.out.println("which number to find?");
//  int num = scanner.nextInt();
//
////  for (int i = 0; i < 3; i++) {
////    System.out.println("enter number");
////    int num = scanner.nextInt();
////    numbers[i] = num;
////  }
////  System.out.println("which indeces to swap?");
////  int indexA = scanner.nextInt();
////  int indexB = scanner.nextInt();
////  swap(numbers, indexA, indexB);
////  for (int i = 0; i < 3; i++) {
////    System.out.println(numbers[i] + " ");
  }

