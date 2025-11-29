package e.j.b;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import e.j.b.o.b;
import java.util.Map;

/* compiled from: Writer.java */
/* loaded from: classes.dex */
public interface m {
    b a(String str, BarcodeFormat barcodeFormat, int i2, int i3, Map<EncodeHintType, ?> map) throws WriterException;
}
