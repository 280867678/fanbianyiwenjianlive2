package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.Log;
import android.util.Xml;
import androidx.constraintlayout.widget.C0391a;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: androidx.constraintlayout.motion.widget.h */
/* loaded from: classes.dex */
public class C0330h {

    /* renamed from: a */
    static HashMap<String, Constructor<? extends AbstractC0307c>> f1597a;

    /* renamed from: b */
    private HashMap<Integer, ArrayList<AbstractC0307c>> f1598b = new HashMap<>();

    static {
        HashMap<String, Constructor<? extends AbstractC0307c>> hashMap = new HashMap<>();
        f1597a = hashMap;
        try {
            hashMap.put("KeyAttribute", C0308d.class.getConstructor(new Class[0]));
            f1597a.put("KeyPosition", C0331i.class.getConstructor(new Class[0]));
            f1597a.put("KeyCycle", C0311f.class.getConstructor(new Class[0]));
            f1597a.put("KeyTimeCycle", C0334k.class.getConstructor(new Class[0]));
            f1597a.put("KeyTrigger", C0336l.class.getConstructor(new Class[0]));
        } catch (NoSuchMethodException e) {
            Log.e("KeyFrames", "unable to load", e);
        }
    }

    public C0330h(Context context, XmlPullParser xmlPullParser) {
        AbstractC0307c abstractC0307c;
        Exception e;
        HashMap<String, C0391a> hashMap;
        AbstractC0307c abstractC0307c2 = null;
        try {
            int eventType = xmlPullParser.getEventType();
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    if (f1597a.containsKey(name)) {
                        try {
                            abstractC0307c = f1597a.get(name).newInstance(new Object[0]);
                        } catch (Exception e2) {
                            abstractC0307c = abstractC0307c2;
                            e = e2;
                        }
                        try {
                            abstractC0307c.mo2166c(context, Xml.asAttributeSet(xmlPullParser));
                            m1847b(abstractC0307c);
                        } catch (Exception e3) {
                            e = e3;
                            Log.e("KeyFrames", "unable to create ", e);
                            abstractC0307c2 = abstractC0307c;
                            continue;
                            eventType = xmlPullParser.next();
                        }
                        abstractC0307c2 = abstractC0307c;
                        continue;
                    } else if (name.equalsIgnoreCase("CustomAttribute") && abstractC0307c2 != null && (hashMap = abstractC0307c2.f1531f) != null) {
                        C0391a.m2188g(context, xmlPullParser, hashMap);
                        continue;
                    }
                } else if (eventType == 3 && "KeyFrameSet".equals(xmlPullParser.getName())) {
                    return;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e4) {
            e4.printStackTrace();
        } catch (XmlPullParserException e5) {
            e5.printStackTrace();
        }
    }

    /* renamed from: b */
    private void m1847b(AbstractC0307c abstractC0307c) {
        if (!this.f1598b.containsKey(Integer.valueOf(abstractC0307c.f1528c))) {
            this.f1598b.put(Integer.valueOf(abstractC0307c.f1528c), new ArrayList<>());
        }
        this.f1598b.get(Integer.valueOf(abstractC0307c.f1528c)).add(abstractC0307c);
    }

    /* renamed from: a */
    public void mo2189a(C0339n c0339n) {
        ArrayList<AbstractC0307c> arrayList = this.f1598b.get(Integer.valueOf(c0339n.f1684b));
        if (arrayList != null) {
            c0339n.mo2202b(arrayList);
        }
        ArrayList<AbstractC0307c> arrayList2 = this.f1598b.get(-1);
        if (arrayList2 != null) {
            Iterator<AbstractC0307c> it = arrayList2.iterator();
            while (it.hasNext()) {
                AbstractC0307c next = it.next();
                if (next.mo2167d(((ConstraintLayout.C0387b) c0339n.f1683a.getLayoutParams()).f1925V)) {
                    c0339n.mo2201a(next);
                }
            }
        }
    }
}
