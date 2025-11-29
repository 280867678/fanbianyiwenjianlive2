package p477jc.pinyin4j;

import java.io.FileNotFoundException;
import java.io.IOException;
import p477jc.sparta.Document;
import p477jc.sparta.ParseException;
import p477jc.sparta.Parser;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: jc.pinyin4j.PinyinRomanizationResource */
/* loaded from: classes.dex */
public class PinyinRomanizationResource {
    private Document pinyinMappingDoc;

    private void setPinyinMappingDoc(Document document) {
        this.pinyinMappingDoc = document;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Document getPinyinMappingDoc() {
        return this.pinyinMappingDoc;
    }

    private PinyinRomanizationResource() {
        initializeResource();
    }

    private void initializeResource() {
        try {
            setPinyinMappingDoc(Parser.parse("", ResourceHelper.getResourceInputStream("/pinyindb/pinyin_mapping.xml")));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        } catch (ParseException e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static PinyinRomanizationResource getInstance() {
        return PinyinRomanizationSystemResourceHolder.theInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: jc.pinyin4j.PinyinRomanizationResource$PinyinRomanizationSystemResourceHolder */
    /* loaded from: classes.dex */
    public static class PinyinRomanizationSystemResourceHolder {
        static final PinyinRomanizationResource theInstance = new PinyinRomanizationResource();

        private PinyinRomanizationSystemResourceHolder() {
        }
    }
}
