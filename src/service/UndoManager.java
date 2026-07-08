package service;

/**
 * Manages undo operations using a custom Stack implementation (LIFO).
 * * Time Complexity Analysis:
 * - Add Action (Push): O(1)
 * - Undo Action (Pop): O(1)
 */
public class UndoManager {

    private class StackNode {
        String action;
        StackNode next;

        public StackNode(String action) {
            this.action = action;
        }
    }

    private StackNode top;

    public UndoManager() {
        top = null;
    }

    /**
     * Pushes an action description to the stack.
     * Complexity: O(1)
     */
    public void addAction(String action) {
        StackNode newNode = new StackNode(action);
        newNode.next = top;
        top = newNode;
    }

    /**
     * Pops the last action from the stack.
     * Complexity: O(1)
     */
    public String undoLastAction() {
        if (top == null) {
            return "No actions to undo.";
        }
        
        String action = top.action;
        top = top.next;
        return action;
    }

    public boolean isEmpty() {
        return top == null;
    }
}