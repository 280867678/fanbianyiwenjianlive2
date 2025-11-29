package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.Log;
import android.util.Xml;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: androidx.constraintlayout.motion.widget.j */
/* loaded from: classes.dex */
public class KeyFrames {

    /* renamed from: a */
    public static final int f2331a = -1;

    /* renamed from: b */
    static HashMap<String, Constructor<? extends Key>> f2332b = new HashMap<>();

    /* renamed from: d */
    private static final String f2333d = "KeyFrames";

    /* renamed from: c */
    private HashMap<Integer, ArrayList<Key>> f2334c = new HashMap<>();

    static {
        try {
            f2332b.put("KeyAttribute", KeyAttributes.class.getConstructor(new Class[0]));
            f2332b.put("KeyPosition", KeyPosition.class.getConstructor(new Class[0]));
            f2332b.put("KeyCycle", KeyCycle.class.getConstructor(new Class[0]));
            f2332b.put("KeyTimeCycle", KeyTimeCycle.class.getConstructor(new Class[0]));
            f2332b.put("KeyTrigger", KeyTrigger.class.getConstructor(new Class[0]));
        } catch (NoSuchMethodException e) {
            Log.e(f2333d, "unable to load", e);
        }
    }

    /* renamed from: a */
    private void m41770a(Key eVar) {
        if (!this.f2334c.containsKey(Integer.valueOf(eVar.f2215c))) {
            this.f2334c.put(Integer.valueOf(eVar.f2215c), new ArrayList<>());
        }
        this.f2334c.get(Integer.valueOf(eVar.f2215c)).add(eVar);
    }

    public KeyFrames(Context context, XmlPullParser xmlPullParser) {
        Exception e;
        Key eVar = null;
        try {
            int eventType = xmlPullParser.getEventType();
            while (eventType != 1) {
                if (eventType != 0) {
                    switch (eventType) {
                        case 2:
                            String name = xmlPullParser.getName();
                            if (f2332b.containsKey(name)) {
                                try {
                                    Key eVar2 = (Key) f2332b.get(name).newInstance(new Object[0]);
                                    try {
                                        eVar2.mo41717a(context, Xml.asAttributeSet(xmlPullParser));
                                        m41770a(eVar2);
                                        eVar = eVar2;
                                    } catch (Exception e2) {
                                        e = e2;
                                        eVar = eVar2;
                                        Log.e(f2333d, "unable to create ", e);
                                        eventType = xmlPullParser.next();
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                }
                            } else if (!(!name.equalsIgnoreCase("CustomAttribute") || eVar == null || eVar.f2218f == null)) {
                                ConstraintAttribute.m40725a(context, xmlPullParser, eVar.f2218f);
                                continue;
                            }
                            break;
                        case 3:
                            if (!"KeyFrameSet".equals(xmlPullParser.getName())) {
                                continue;
                            } else {
                                return;
                            }
                        default:
                            continue;
                    }
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e4) {
            e4.printStackTrace();
        } catch (XmlPullParserException e5) {
            e5.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m41769a(MotionController pVar) {
        ArrayList<Key> arrayList = this.f2334c.get(Integer.valueOf(pVar.f2513o));
        if (arrayList != null) {
            pVar.m41668a(arrayList);
        }
        ArrayList<Key> arrayList2 = this.f2334c.get(-1);
        if (arrayList2 != null) {
            Iterator<Key> it = arrayList2.iterator();
            while (it.hasNext()) {
                Key next = it.next();
                if (next.m41873a(((ConstraintLayout.LayoutParams) pVar.f2512n.getLayoutParams()).f3557an)) {
                    pVar.m41672a(next);
                }
            }
        }
    }

    /* renamed from: a */
    static String m41771a(int i, Context context) {
        return context.getResources().getResourceEntryName(i);
    }

    /* renamed from: a */
    public Set<Integer> m41773a() {
        return this.f2334c.keySet();
    }

    /* renamed from: a */
    public ArrayList<Key> m41772a(int i) {
        return this.f2334c.get(Integer.valueOf(i));
    }
}
