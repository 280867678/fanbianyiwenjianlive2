package com.zzhoujay.markdown.parser;

/* loaded from: classes4.dex */
public class LineQueue {
    private Line curr;
    private Line last;
    private Line root;

    public LineQueue(Line line) {
        this.root = line;
        this.curr = line;
        this.last = line;
        while (this.last.nextLine() != null) {
            this.last = this.last.nextLine();
        }
    }

    private LineQueue(LineQueue lineQueue, Line line) {
        this.root = lineQueue.root;
        this.last = lineQueue.last;
        this.curr = line;
    }

    public Line nextLine() {
        return this.curr.nextLine();
    }

    public Line prevLine() {
        return this.curr.prevLine();
    }

    public Line currLine() {
        return this.curr;
    }

    public boolean next() {
        if (this.curr.nextLine() == null) {
            return false;
        }
        this.curr = this.curr.nextLine();
        return true;
    }

    public void append(Line line) {
        this.last.add(line);
        this.last = line;
    }

    public Line removeCurrLine() {
        Line line;
        Line line2 = this.curr;
        Line line3 = this.last;
        if (line2 == line3) {
            line = line3.prevLine();
        } else {
            line = line2.nextLine();
            if (this.curr == this.root) {
                this.root = line;
            }
        }
        this.curr.remove();
        Line line4 = this.curr;
        this.curr = line;
        return line4;
    }

    public void removeNextLine() {
        this.curr.removeNext();
    }

    public void removePrevLine() {
        if (this.root == this.curr.prevLine()) {
            this.root = this.curr;
        }
        this.curr.removePrev();
    }

    public LineQueue copy() {
        return new LineQueue(this, this.curr);
    }

    public void reset() {
        this.curr = this.root;
    }

    public boolean empty() {
        return this.curr == null || this.root == null || this.last == null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Line line = this.root; line != null; line = line.nextLine()) {
            sb.append(line.toString());
            sb.append(",");
        }
        return "{" + sb.toString() + "}";
    }
}
