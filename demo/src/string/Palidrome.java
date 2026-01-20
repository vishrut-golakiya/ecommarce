package string;

import java.util.LinkedHashMap;

public class Palidrome {

	public static void subPalidrome(String s) {
		int count = 0;
		for (int i = 0; i < s.length(); i++) {
			for (int j = i + 1; j < s.length(); j++) {

				if (isPalidrome(i, j, s)) {
				}

			}

		}

	}

	private static boolean isPalidrome(int i, int j, String s) {

		// TODO Auto-generated method stub
		return false;
	}

	public Node mergeTwoLists(Node l1, Node l2) {

		Node dummy = new Node(-1);
		Node current = dummy;

		while (l1 != null && l2 != null) {
			if (l1.val <= l2.val) {
				current.next = l1;
				l1 = l1.next;
			} else {
				current.next = l2;
				l2 = l2.next;
			}
			current = current.next;
		}

		if (l1 != null) {
			current.next = l1;
		}

		if (l2 != null) {
			current.next = l2;
		}

		return dummy.next;
	}

//	public boolean exist(char[][] board, String word) {
//		word.charAt(0);
//		for()
//		return true;
//	}
	public int romanToInt(String s) {
        LinkedHashMap<Character,Integer> map = new LinkedHashMap<>();
        map.put('M',1000);
        map.put('D',500);
        map.put('C',100);
        map.put('L',50);
        map.put('X',10);
        map.put('V',5);
        map.put('I',1);

        for(int i=0; i<s.length(); i++){
            Character ch = s.charAt(i);
        }
        return 0;
    }
}
