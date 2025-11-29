package p477jc.sparta.xpath;

/* renamed from: jc.sparta.xpath.AttrEqualsExpr */
/* loaded from: classes.dex */
public class AttrEqualsExpr extends AttrCompareExpr {
    /* JADX INFO: Access modifiers changed from: package-private */
    public AttrEqualsExpr(String str, String str2) {
        super(str, str2);
    }

    @Override // p477jc.sparta.xpath.BooleanExpr
    public void accept(BooleanExprVisitor booleanExprVisitor) throws XPathException {
        booleanExprVisitor.visit(this);
    }

    @Override // p477jc.sparta.xpath.AttrExpr
    public String toString() {
        return toString("=");
    }
}
