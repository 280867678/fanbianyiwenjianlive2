package com.slzhibo.library.utils.emoji;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class EmojiTrie {
    private Node root = new Node();

    public enum Matches {
        EXACTLY,
        POSSIBLY,
        IMPOSSIBLE;

        public boolean exactMatch() {
            return this == EXACTLY;
        }

        public boolean impossibleMatch() {
            return this == IMPOSSIBLE;
        }
    }

    private class Node {
        private Map<Character, Node> children;
        private Emoji emoji;

        private Node() {
            this.children = new HashMap();
        }

        private void setEmoji(Emoji emoji) {
            this.emoji = emoji;
        }

        private Emoji getEmoji() {
            return this.emoji;
        }

        private boolean hasChild(char c) {
            return this.children.containsKey(Character.valueOf(c));
        }

        private void addChild(char c) {
            this.children.put(Character.valueOf(c), new Node());
        }

        private Node getChild(char c) {
            return (Node) this.children.get(Character.valueOf(c));
        }

        private boolean isEndOfEmoji() {
            return this.emoji != null;
        }
    }

    public EmojiTrie(Collection<Emoji> collection) {
        for (Emoji emoji : collection) {
            Node node = this.root;
            for (char c : emoji.getUnicode().toCharArray()) {
                if (!node.hasChild(c)) {
                    node.addChild(c);
                }
                node = node.getChild(c);
            }
            node.setEmoji(emoji);
        }
    }

    public Matches isEmoji(char[] cArr) {
        if (cArr == null) {
            return Matches.POSSIBLY;
        }
        Node node = this.root;
        for (char c : cArr) {
            if (!node.hasChild(c)) {
                return Matches.IMPOSSIBLE;
            }
            node = node.getChild(c);
        }
        return node.isEndOfEmoji() != null ? Matches.EXACTLY : Matches.POSSIBLY;
    }

    public Emoji getEmoji(String str) {
        Node node = this.root;
        for (char c : str.toCharArray()) {
            if (!node.hasChild(c)) {
                return null;
            }
            node = node.getChild(c);
        }
        return node.getEmoji();
    }
}
