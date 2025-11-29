package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.Log;
import android.util.Xml;
import androidx.constraintlayout.widget.C0402a;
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
public class C0341h {

    /* renamed from: a */
    static HashMap<String, Constructor<? extends AbstractC0318c>> f1597a;

    /* renamed from: b */
    private HashMap<Integer, ArrayList<AbstractC0318c>> f1598b = new HashMap<>();

    static {
        HashMap<String, Constructor<? extends AbstractC0318c>> hashMap = new HashMap<>();
        f1597a = hashMap;
        try {
            hashMap.put("KeyAttribute", C0319d.class.getConstructor(new Class[0]));
            f1597a.put("KeyPosition", C0342i.class.getConstructor(new Class[0]));
            f1597a.put("KeyCycle", C0322f.class.getConstructor(new Class[0]));
            f1597a.put("KeyTimeCycle", C0345k.class.getConstructor(new Class[0]));
            f1597a.put("KeyTrigger", C0347l.class.getConstructor(new Class[0]));
        } catch (NoSuchMethodException e) {
            Log.e("KeyFrames", "unable to load", e);
        }
    }

    public C0341h(Context context, XmlPullParser xmlPullParser) {
        AbstractC0318c abstractC0318c;
        Exception e;
        HashMap<String, C0402a> hashMap;
        AbstractC0318c abstractC0318c2 = null;
        try {
            int eventType = xmlPullParser.getEventType();
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    if (f1597a.containsKey(name)) {
                        try {
                            abstractC0318c = f1597a.get(name).newInstance(new Object[0]);
                        } catch (Exception e2) {
                            abstractC0318c = abstractC0318c2;
                            e = e2;
                        }
                        try {
                            abstractC0318c.mo25147c(context, Xml.asAttributeSet(xmlPullParser));
                            m25188b(abstractC0318c);
                        } catch (Exception e3) {
                            e = e3;
                            Log.e("KeyFrames", "unable to create ", e);
                            abstractC0318c2 = abstractC0318c;
                            continue;
                            eventType = xmlPullParser.next();
                        }
                        abstractC0318c2 = abstractC0318c;
                        continue;
                    } else if (name.equalsIgnoreCase("CustomAttribute") && abstractC0318c2 != null && (hashMap = abstractC0318c2.f1531f) != null) {
                        C0402a.m24892g(context, xmlPullParser, hashMap);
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
    private void m25188b(AbstractC0318c abstractC0318c) {
        if (!this.f1598b.containsKey(Integer.valueOf(abstractC0318c.f1528c))) {
            this.f1598b.put(Integer.valueOf(abstractC0318c.f1528c), new ArrayList<>());
        }
        this.f1598b.get(Integer.valueOf(abstractC0318c.f1528c)).add(abstractC0318c);
    }

    /* renamed from: a */
    public void m25189a(C0350n c0350n) {
        ArrayList<AbstractC0318c> arrayList = this.f1598b.get(Integer.valueOf(c0350n.f1684b));
        if (arrayList != null) {
            c0350n.m25121b(arrayList);
        }
        ArrayList<AbstractC0318c> arrayList2 = this.f1598b.get(-1);
        if (arrayList2 != null) {
            Iterator<AbstractC0318c> it = arrayList2.iterator();
            while (it.hasNext()) {
                AbstractC0318c next = it.next();
                if (next.m25278d(((ConstraintLayout.C0398b) c0350n.f1683a.getLayoutParams()).f1925V)) {
                    c0350n.m25122a(next);
                }
            }
        }
    }
}
