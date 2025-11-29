package p477jc.sparta.xpath;

/* renamed from: jc.sparta.xpath.AttrLessExpr */
/* loaded from: classes.dex */
public class AttrLessExpr extends AttrRelationalExpr {
    public AttrLessExpr(String str, int i) {
        super(str, i);
    }

    @Override // p477jc.sparta.xpath.BooleanExpr
    public void accept(BooleanExprVisitor booleanExprVisitor) throws XPathException {
        booleanExprVisitor.visit(this);
    }

    @Override // p477jc.sparta.xpath.AttrExpr
    public String toString() {
        return toString("<");
    }
}
