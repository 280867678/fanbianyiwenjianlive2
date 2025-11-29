package cd;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import org.xmlpull.v1.XmlPullParser;
import rxc.internal.operators.CryptoBox;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC22935(11)
/* renamed from: cd.̗̖̖̖̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22672 implements AbstractC22670 {
    @Override // cd.AbstractC22670
    /* renamed from: ̗ */
    public Drawable mo69222(@AbstractC22905 Context context, @AbstractC22905 XmlPullParser xmlPullParser, @AbstractC22905 AttributeSet attributeSet, @AbstractC22926 Resources.Theme theme) {
        try {
            return C22499.m69367(context, context.getResources(), xmlPullParser, attributeSet, theme);
        } catch (Exception e) {
            Log.e(CryptoBox.decrypt("FF82A6FA580CF0D5E99263FEB9AF05D54F133924A3B383FC"), CryptoBox.decrypt("09C834454C4204D57A4DEF4BC7126780F056513F278959B7AC44828805249F98FE0C3D51DFDA60CF42DDB37DC480753F"), e);
            return null;
        }
    }
}
