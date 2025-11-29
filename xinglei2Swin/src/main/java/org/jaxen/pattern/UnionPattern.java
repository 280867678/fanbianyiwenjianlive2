package org.jaxen.pattern;

import org.jaxen.Context;
import org.jaxen.JaxenException;

public class UnionPattern extends Pattern {
    private Pattern lhs;
    private String matchesNodeName = null;
    private short nodeType = (short) 0;
    private Pattern rhs;

    public UnionPattern(Pattern pattern, Pattern pattern2) {
        this.lhs = pattern;
        this.rhs = pattern2;
        init();
    }

    public Pattern getLHS() {
        return this.lhs;
    }

    public void setLHS(Pattern pattern) {
        this.lhs = pattern;
        init();
    }

    public Pattern getRHS() {
        return this.rhs;
    }

    public void setRHS(Pattern pattern) {
        this.rhs = pattern;
        init();
    }

    public boolean matches(Object obj, Context context) throws JaxenException {
        if (!this.lhs.matches(obj, context)) {
            if (this.rhs.matches(obj, context) == null) {
                return null;
            }
        }
        return true;
    }

    public Pattern[] getUnionPatterns() {
        return new Pattern[]{this.lhs, this.rhs};
    }

    public short getMatchType() {
        return this.nodeType;
    }

    public String getMatchesNodeName() {
        return this.matchesNodeName;
    }

    public Pattern simplify() {
        this.lhs = this.lhs.simplify();
        this.rhs = this.rhs.simplify();
        init();
        return this;
    }

    public String getText() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.lhs.getText());
        stringBuffer.append(" | ");
        stringBuffer.append(this.rhs.getText());
        return stringBuffer.toString();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(super.toString());
        stringBuffer.append("[ lhs: ");
        stringBuffer.append(this.lhs);
        stringBuffer.append(" rhs: ");
        stringBuffer.append(this.rhs);
        stringBuffer.append(" ]");
        return stringBuffer.toString();
    }

    private void init() {
        short matchType = this.lhs.getMatchType();
        if (matchType != this.rhs.getMatchType()) {
            matchType = (short) 0;
        }
        this.nodeType = matchType;
        String matchesNodeName = this.lhs.getMatchesNodeName();
        String matchesNodeName2 = this.rhs.getMatchesNodeName();
        this.matchesNodeName = null;
        if (matchesNodeName != null && matchesNodeName2 != null && matchesNodeName.equals(matchesNodeName2)) {
            this.matchesNodeName = matchesNodeName;
        }
    }
}
