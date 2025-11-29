package p477jc.sparta;

/* renamed from: jc.sparta.DefaultParseHandler */
/* loaded from: classes.dex */
public class DefaultParseHandler implements ParseHandler {
    private ParseSource parseSource_ = null;

    @Override // p477jc.sparta.ParseHandler
    public void characters(char[] cArr, int i, int i2) throws ParseException {
    }

    @Override // p477jc.sparta.ParseHandler
    public void endDocument() throws ParseException {
    }

    @Override // p477jc.sparta.ParseHandler
    public void endElement(Element element) throws ParseException {
    }

    @Override // p477jc.sparta.ParseHandler
    public void startDocument() throws ParseException {
    }

    @Override // p477jc.sparta.ParseHandler
    public void startElement(Element element) throws ParseException {
    }

    @Override // p477jc.sparta.ParseHandler
    public void setParseSource(ParseSource parseSource) {
        this.parseSource_ = parseSource;
    }

    @Override // p477jc.sparta.ParseHandler
    public ParseSource getParseSource() {
        return this.parseSource_;
    }
}
