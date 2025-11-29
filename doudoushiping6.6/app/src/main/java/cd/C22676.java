package cd;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import org.xmlpull.v1.XmlPullParser;
import rxc.internal.operators.CryptoBox;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̗̖̖̖̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22676 implements AbstractC22670 {
    @Override // cd.AbstractC22670
    /* renamed from: ̗ */
    public Drawable mo69222(@AbstractC22905 Context context, @AbstractC22905 XmlPullParser xmlPullParser, @AbstractC22905 AttributeSet attributeSet, @AbstractC22926 Resources.Theme theme) {
        try {
            return C22369.m69608(context.getResources(), xmlPullParser, attributeSet, theme);
        } catch (Exception e) {
            Log.e(CryptoBox.decrypt("69626E8ECE9CF87564DBDDE29C702CFF3C73214AD277589E"), CryptoBox.decrypt("09C834454C4204D57A4DEF4BC7126780F056513F278959B7B393FFAC3A969718482F44839DCC2FD6"), e);
            return null;
        }
    }
}
