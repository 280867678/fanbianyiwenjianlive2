package tencent.p705w;

import android.content.Context;
import android.util.Log;
import android.util.Xml;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import tencent.p020a0.ConstraintAttribute;

/* renamed from: tencent.w.g */
/* loaded from: classes.dex */
public class KeyFrames {

    /* renamed from: b */
    public static HashMap<String, Constructor<? extends AbstractC5979b>> f22899b;

    /* renamed from: a */
    public HashMap<Integer, ArrayList<AbstractC5979b>> f22900a = new HashMap<>();

    static {
        HashMap<String, Constructor<? extends AbstractC5979b>> hashMap = new HashMap<>();
        f22899b = hashMap;
        try {
            hashMap.put("KeyAttribute", KeyAttributes.class.getConstructor(new Class[0]));
            f22899b.put("KeyPosition", KeyPosition.class.getConstructor(new Class[0]));
            f22899b.put("KeyCycle", KeyCycle.class.getConstructor(new Class[0]));
            f22899b.put("KeyTimeCycle", KeyTimeCycle.class.getConstructor(new Class[0]));
            f22899b.put("KeyTrigger", KeyTrigger.class.getConstructor(new Class[0]));
        } catch (NoSuchMethodException e) {
            Log.e("KeyFrames", "unable to load", e);
        }
    }

    public KeyFrames(Context context, XmlPullParser xmlPullParser) {
        AbstractC5979b bVar;
        Exception e;
        HashMap<String, ConstraintAttribute> hashMap;
        try {
            int eventType = xmlPullParser.getEventType();
            AbstractC5979b bVar2 = null;
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    if (f22899b.containsKey(name)) {
                        try {
                            bVar = f22899b.get(name).newInstance(new Object[0]);
                        } catch (Exception e2) {
                            e = e2;
                            bVar = bVar2;
                        }
                        try {
                            bVar.mo2023c(context, Xml.asAttributeSet(xmlPullParser));
                            m2027b(bVar);
                        } catch (Exception e3) {
                            e = e3;
                            Log.e("KeyFrames", "unable to create ", e);
                            bVar2 = bVar;
                            eventType = xmlPullParser.next();
                        }
                        bVar2 = bVar;
                    } else if (!(!name.equalsIgnoreCase("CustomAttribute") || bVar2 == null || (hashMap = bVar2.f22843d) == null)) {
                        ConstraintAttribute.m9955e(context, xmlPullParser, hashMap);
                    }
                } else if (eventType == 3) {
                    if ("KeyFrameSet".equals(xmlPullParser.getName())) {
                        return;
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
    public void m2028a(MotionController mVar) {
        ArrayList<AbstractC5979b> arrayList = this.f22900a.get(Integer.valueOf(mVar.f22967b));
        if (arrayList != null) {
            mVar.f22987v.addAll(arrayList);
        }
        ArrayList<AbstractC5979b> arrayList2 = this.f22900a.get(-1);
        if (arrayList2 != null) {
            Iterator<AbstractC5979b> it = arrayList2.iterator();
            while (it.hasNext()) {
                AbstractC5979b next = it.next();
                String str = ((ConstraintLayout.C0102a) mVar.f22966a.getLayoutParams()).f723U;
                String str2 = next.f22842c;
                if ((str2 == null || str == null) ? false : str.matches(str2)) {
                    mVar.f22987v.add(next);
                }
            }
        }
    }

    /* renamed from: b */
    public final void m2027b(AbstractC5979b bVar) {
        if (!this.f22900a.containsKey(Integer.valueOf(bVar.f22841b))) {
            this.f22900a.put(Integer.valueOf(bVar.f22841b), new ArrayList<>());
        }
        this.f22900a.get(Integer.valueOf(bVar.f22841b)).add(bVar);
    }
}
