package p477jc.sparta.xpath;

/* renamed from: jc.sparta.xpath.TextTest */
/* loaded from: classes.dex */
public class TextTest extends NodeTest {
    static final TextTest INSTANCE = new TextTest();

    @Override // p477jc.sparta.xpath.NodeTest
    public boolean isStringValue() {
        return true;
    }

    public String toString() {
        return "text()";
    }

    private TextTest() {
    }

    @Override // p477jc.sparta.xpath.NodeTest
    public void accept(Visitor visitor) throws XPathException {
        visitor.visit(this);
    }
}
