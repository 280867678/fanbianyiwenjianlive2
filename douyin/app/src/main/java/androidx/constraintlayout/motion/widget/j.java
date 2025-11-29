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

/* compiled from: KeyFrames.java */
/* loaded from: classes.dex */
public class j {

    /* renamed from: b  reason: collision with root package name */
    public static final int f380b = -1;

    /* renamed from: c  reason: collision with root package name */
    static HashMap<String, Constructor<? extends e>> f381c = new HashMap<>();

    /* renamed from: d  reason: collision with root package name */
    private static final String f382d = "KeyFrames";

    /* renamed from: a  reason: collision with root package name */
    private HashMap<Integer, ArrayList<e>> f383a = new HashMap<>();

    static {
        try {
            f381c.put("KeyAttribute", f.class.getConstructor(new Class[0]));
            f381c.put("KeyPosition", k.class.getConstructor(new Class[0]));
            f381c.put("KeyCycle", h.class.getConstructor(new Class[0]));
            f381c.put("KeyTimeCycle", m.class.getConstructor(new Class[0]));
            f381c.put("KeyTrigger", n.class.getConstructor(new Class[0]));
        } catch (NoSuchMethodException e) {
            Log.e(f382d, "unable to load", e);
        }
    }

    public j(Context context, XmlPullParser xmlPullParser) {
        Exception e;
        e eVar;
        e eVar2 = null;
        try {
            int eventType = xmlPullParser.getEventType();
            while (eventType != 1) {
                if (eventType != 0) {
                    if (eventType == 2) {
                        String name = xmlPullParser.getName();
                        if (f381c.containsKey(name)) {
                            try {
                                eVar = (e) f381c.get(name).newInstance(new Object[0]);
                            } catch (Exception e2) {
                                e = e2;
                            }
                            try {
                                eVar.a(context, Xml.asAttributeSet(xmlPullParser));
                                a(eVar);
                                eVar2 = eVar;
                            } catch (Exception e3) {
                                e = e3;
                                eVar2 = eVar;
                                Log.e(f382d, "unable to create ", e);
                                eventType = xmlPullParser.next();
                            }
                        } else if (!(!name.equalsIgnoreCase("CustomAttribute") || eVar2 == null || eVar2.e == null)) {
                            ConstraintAttribute.a(context, xmlPullParser, eVar2.e);
                        }
                    } else if (eventType == 3) {
                        if ("KeyFrameSet".equals(xmlPullParser.getName())) {
                            return;
                        }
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

    private void a(e eVar) {
        if (!this.f383a.containsKey(Integer.valueOf(eVar.f356b))) {
            this.f383a.put(Integer.valueOf(eVar.f356b), new ArrayList<>());
        }
        this.f383a.get(Integer.valueOf(eVar.f356b)).add(eVar);
    }

    public void a(p pVar) {
        ArrayList<e> arrayList = this.f383a.get(Integer.valueOf(pVar.f397b));
        if (arrayList != null) {
            pVar.a(arrayList);
        }
        ArrayList<e> arrayList2 = this.f383a.get(-1);
        if (arrayList2 != null) {
            Iterator<e> it = arrayList2.iterator();
            while (it.hasNext()) {
                e next = it.next();
                if (next.a(((ConstraintLayout.LayoutParams) pVar.f396a.getLayoutParams()).V)) {
                    pVar.a(next);
                }
            }
        }
    }

    static String a(int i, Context context) {
        return context.getResources().getResourceEntryName(i);
    }

    public Set<Integer> a() {
        return this.f383a.keySet();
    }

    public ArrayList<e> a(int i) {
        return this.f383a.get(Integer.valueOf(i));
    }
}
