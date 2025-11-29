package p477jc.pinyin4j;

import java.io.FileNotFoundException;
import java.io.IOException;
import p477jc.sparta.Document;
import p477jc.sparta.ParseException;
import p477jc.sparta.Parser;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: jc.pinyin4j.GwoyeuRomatzyhResource */
/* loaded from: classes.dex */
public class GwoyeuRomatzyhResource {
    private Document pinyinToGwoyeuMappingDoc;

    private void setPinyinToGwoyeuMappingDoc(Document document) {
        this.pinyinToGwoyeuMappingDoc = document;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Document getPinyinToGwoyeuMappingDoc() {
        return this.pinyinToGwoyeuMappingDoc;
    }

    private GwoyeuRomatzyhResource() {
        initializeResource();
    }

    private void initializeResource() {
        try {
            setPinyinToGwoyeuMappingDoc(Parser.parse("", ResourceHelper.getResourceInputStream("/pinyindb/pinyin_gwoyeu_mapping.xml")));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        } catch (ParseException e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static GwoyeuRomatzyhResource getInstance() {
        return GwoyeuRomatzyhSystemResourceHolder.theInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: jc.pinyin4j.GwoyeuRomatzyhResource$GwoyeuRomatzyhSystemResourceHolder */
    /* loaded from: classes.dex */
    public static class GwoyeuRomatzyhSystemResourceHolder {
        static final GwoyeuRomatzyhResource theInstance = new GwoyeuRomatzyhResource();

        private GwoyeuRomatzyhSystemResourceHolder() {
        }
    }
}
