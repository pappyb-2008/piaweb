/**Skip to main content
Side panel
obje
Хичээл 2
Регистрийн дугаараас мэдээлэл гарган авах (Гэрийн даалгавар)

Регистрийн дугаараас мэдээлэл гарган авах (Гэрийн даалгавар)
Completion requirements
import java.time.Year;
import java.util.*;

//Integer.parseInt(Year.now().toString()) үйлдэл ашигласан байгаа
//Year.now() энэ нь 4 оронтой тоог Date төрөлтэй буцаана
//Year.now().toString() үүнийг тэмдэгт мөр болгоно
//Үүнээсээ цааш Integer болгох боломжтой болох юм
  */
 import java.util.*;
 import java.time.Year;
public class Register {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println(Year.now());
		System.out.println("Регистрийн дугаараа оруулна уу.");
		String register;
		register = scanner.nextLine().toUpperCase();

		String birthPlace;
		String year;
		String month;
		String day;
		String gender;

		if ((register.length() == 10) && (register.charAt(0) >= 'А' && register.charAt(0) <= 'Я')
				&& (register.charAt(1) >= 'А' && register.charAt(1) <= 'Я')) {
			birthPlace = register.substring(0, 1);
			year = register.substring(2, 4);
			month = register.substring(4, 6);
			day = register.substring(6, 8);
			gender = register.substring(8, 9);

			// Төрсөн он олох
			if (Integer.parseInt(month) <= 12) {
				year = String.valueOf(1900 + Integer.parseInt(year));
			} else {
				year = String.valueOf(2000 + Integer.parseInt(year));
				// 2000 оноос хойш төрсөн бол сараас 20 хасна
				month = String.valueOf(Integer.parseInt(month) - 20);
			}

			// Төрсөн газрын нэр олох
			switch (birthPlace) {
			case "А":
				birthPlace = "Архангай";
				break;
			case "Б":
				birthPlace = "Баян-Өлгий";
				break;
			case "В":
				birthPlace = "Баянхонгор";
				break;
			case "Г":
				birthPlace = "Булган";
				break;
			case "Д":
				birthPlace = "Говь-Алтай";
				break;
			case "Е":
				birthPlace = "Дорноговь";
				break;
			case "Ж":
				birthPlace = "Дорнод";
				break;
			case "З":
				birthPlace = "Дундговь";
				break;
			case "И":
				birthPlace = "Завхан";
				break;
			case "Й":
				birthPlace = "Өвөрхангай";
				break;
			case "К":
				birthPlace = "Өмнөговь";
				break;
			case "Л":
				birthPlace = "Сүхбаатар";
				break;
			case "М":
				birthPlace = "Сэлэнгэ";
				break;
			case "Н":
				birthPlace = "Төв";
				break;
			case "О":
				birthPlace = "Увс";
			case "П":
				birthPlace = "Ховд";
			case "Р":
				birthPlace = "Хөвсгөл";
				break;
			case "С":
				birthPlace = "Хэнтий";
				break;
			case "Т":
				birthPlace = "Дархан-Уул";
				break;
			case "Ф":
				birthPlace = "Орхон";
				break;
			case "Х":
				birthPlace = "Говьсүмбэр";
				break;
			case "У":
				birthPlace = "Улаанбаатар";
				break;
			default:
				birthPlace = "Төрсөн газар тодорхойгүй";
				break;
			}

			// Нас олох
			int age = (Integer.parseInt(Year.now().toString()) - Integer.parseInt(year));
			int retirementAge = 0;

			// Хүйс болон тэтгэвэрт гарах нас
			if (Integer.parseInt(gender) % 2 == 0) {
				gender = "Эмэгтэй";
				retirementAge = Integer.parseInt(year) + 55;
			} else {
				gender = "Эрэгтэй";
				retirementAge = Integer.parseInt(year) + 60;
			}
			System.out.println("1) төрсөн газар: " + birthPlace);
			System.out.println("2) төрсөн он, сар, өдөр: " + year + ", " + month + ", " + day);
			System.out.println("3) хүйс: " + gender);
			System.out.println("4) нас: " + age);
			System.out.println("5) тэтгэвэрт гарах жил: " + retirementAge);
			// Насанд хүрсэн эсэх
			if ((Integer.parseInt(Year.now().toString()) - 16) > Integer.parseInt(year)) {
				System.out.println("6) насанд хүрсэн эсэх: Тийм");
			} else {
				System.out.println("6) тэтгэвэрт гарах жил: Үгүй");
			}
		} else {
			System.out.println(register + " шаардлага хангахгүй байна.");
		}
	}
}
/** Last modified: Saturday, 26 October 2024, 9:34 AM */