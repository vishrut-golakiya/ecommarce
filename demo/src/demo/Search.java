package demo;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;


public class Search {
	public static void main(String[] args) {
		int[] p= {7,6,4,3,1};
		System.out.println(max(p));
	}
	public static int max(int[] p) {
		int max=0;
		for(int i=0; i<p.length-1; i++) {
			
			for(int j=i+1; j<p.length; j++) {
				if(p[i]<p[j] && (p[j]-p[i])>max) {
					max= p[j]-p[i];
				}
			}
		}
		return max;
	}
	
	public static int one(int[] p) {
		int v=p[0];
		return v;
		
	}	
	

    public List<Integer> preorderTraversal(TreeNode root) {
    	List<Integer> result = new ArrayList<>();
        if (root == null) return result;

        Stack<TreeNode> stack = new Stack<>();
        stack.push(root);

        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            result.add(node.val);

            if (node.right != null) stack.push(node.right);
            if (node.left != null) stack.push(node.left);
        }

        return result;
        
    }
    
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) return result;

        Stack<TreeNode> stack = new Stack<>();
        TreeNode prev = null;

        while (!stack.isEmpty() || root != null) {
            if (root != null) {
                stack.push(root);
                root = root.left;
            } else {
                TreeNode curr = stack.peek();
                if (curr.right != null && curr.right != prev) {
                    root = curr.right;
                } else {
                    result.add(curr.val);
                    prev = stack.pop();
                }
            }
        }
        return result;
        
    }
    



//   
       public ListNode removeElements(ListNode head, int val) {
           ListNode local= head;
           
           return head;
           
       }
   
}


