package cd;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.XmlResourceParser;
import android.support.annotation.RestrictTo;
import android.support.p019v4.internal.view.SupportMenu;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import rxc.internal.operators.CryptoBox;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̗̗̗̙̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22857 extends MenuInflater {
    static final String LOG_TAG = "SupportMenuInflater";
    static final int NO_ID = 0;

    /* renamed from: ̗̖̖̖̗̖̙  reason: not valid java name and contains not printable characters */
    private static final String f69335 = "menu";

    /* renamed from: ̗̖̖̙̖̖̗  reason: not valid java name and contains not printable characters */
    private static final String f69337 = "item";

    /* renamed from: ̗̖̖̙̖̗̙  reason: not valid java name and contains not printable characters */
    private static final String f69338 = "group";
    Context mContext;

    /* renamed from: ̗̖̙̖̖̖̖  reason: not valid java name and contains not printable characters */
    final Object[] f69340;

    /* renamed from: ̗̙̙̖̖̖̖  reason: not valid java name and contains not printable characters */
    final Object[] f69341;

    /* renamed from: ̗̙̙̖̖̗̖  reason: not valid java name and contains not printable characters */
    private Object f69342;

    /* renamed from: ̗̖̖̙̖̖̖  reason: not valid java name and contains not printable characters */
    static final Class<?>[] f69336 = {Context.class};

    /* renamed from: ̗̙̙̙̙̙̗  reason: not valid java name and contains not printable characters */
    static final Class<?>[] f69339 = f69336;

    public C22857(Context context) {
        super(context);
        this.mContext = context;
        this.f69340 = new Object[]{context};
        this.f69341 = this.f69340;
    }

    @Override // android.view.MenuInflater
    public void inflate(@AbstractC22650 int i, Menu menu) {
        if (!(menu instanceof SupportMenu)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        try {
            try {
                try {
                    xmlResourceParser = this.mContext.getResources().getLayout(i);
                    m68928(xmlResourceParser, Xml.asAttributeSet(xmlResourceParser), menu);
                } catch (XmlPullParserException e) {
                    throw new InflateException(CryptoBox.decrypt("EEEC4B7FD7A0305EB5287E1C66E79BDBBBF923214E077B61D2446D6BD59AC703"), e);
                }
            } catch (IOException e2) {
                throw new InflateException(CryptoBox.decrypt("EEEC4B7FD7A0305EB5287E1C66E79BDBBBF923214E077B61D2446D6BD59AC703"), e2);
            }
        } finally {
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
        }
    }

    /* renamed from: ̗ */
    private void m68928(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        C22862 r0 = new C22862(this, menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType != 2) {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            } else {
                String name = xmlPullParser.getName();
                if (name.equals(CryptoBox.decrypt("89A52F6E1786CEFD"))) {
                    eventType = xmlPullParser.next();
                } else {
                    throw new RuntimeException(CryptoBox.decrypt("07BC86B072CDC5DC3E5E839C2A235CA70B01159CB51EA253") + name);
                }
            }
        }
        int i = eventType;
        String str = null;
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            switch (i) {
                case 1:
                    throw new RuntimeException(CryptoBox.decrypt("34BD8335CA1FA9FF6228AE5D2B435E688F58FCFFEB4547E51D13FA051F10F43B"));
                case 2:
                    if (!z2) {
                        String name2 = xmlPullParser.getName();
                        if (!name2.equals(CryptoBox.decrypt("B74157F5CFBD9491"))) {
                            if (!name2.equals(CryptoBox.decrypt("108D827BDD94FA76"))) {
                                if (!name2.equals(CryptoBox.decrypt("89A52F6E1786CEFD"))) {
                                    str = name2;
                                    z2 = true;
                                    break;
                                } else {
                                    m68928(xmlPullParser, attributeSet, r0.m73305());
                                    break;
                                }
                            } else {
                                r0.m68898(attributeSet);
                                break;
                            }
                        } else {
                            r0.m68899(attributeSet);
                            break;
                        }
                    } else {
                        break;
                    }
                case 3:
                    String name3 = xmlPullParser.getName();
                    if (!z2 || !name3.equals(str)) {
                        if (!name3.equals(CryptoBox.decrypt("B74157F5CFBD9491"))) {
                            if (!name3.equals(CryptoBox.decrypt("108D827BDD94FA76"))) {
                                if (!name3.equals(CryptoBox.decrypt("89A52F6E1786CEFD"))) {
                                    break;
                                } else {
                                    z = true;
                                    break;
                                }
                            } else if (!r0.m73306()) {
                                if (r0.f69378 != null && r0.f69378.hasSubMenu()) {
                                    r0.m73305();
                                    break;
                                } else {
                                    r0.m73308();
                                    break;
                                }
                            } else {
                                break;
                            }
                        } else {
                            r0.m73307();
                            break;
                        }
                    } else {
                        str = null;
                        z2 = false;
                        break;
                    }
                    break;
            }
            i = xmlPullParser.next();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̙̗̙̖̙  reason: not valid java name and contains not printable characters */
    public Object m73297() {
        if (this.f69342 == null) {
            this.f69342 = m68929(this.mContext);
        }
        return this.f69342;
    }

    /* renamed from: ̖̖ */
    private Object m68929(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? m68929(((ContextWrapper) obj).getBaseContext()) : obj;
    }
}
