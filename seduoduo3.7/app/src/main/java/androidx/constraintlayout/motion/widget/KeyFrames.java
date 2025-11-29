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
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class KeyFrames {

    /* renamed from: a */
    public static HashMap<String, Constructor<? extends Key>> f1735a = new HashMap<>();

    /* renamed from: b */
    public HashMap<Integer, ArrayList<Key>> f1736b = new HashMap<>();

    static {
        try {
            f1735a.put("KeyAttribute", KeyAttributes.class.getConstructor(new Class[0]));
            f1735a.put("KeyPosition", KeyPosition.class.getConstructor(new Class[0]));
            f1735a.put("KeyCycle", KeyCycle.class.getConstructor(new Class[0]));
            f1735a.put("KeyTimeCycle", KeyTimeCycle.class.getConstructor(new Class[0]));
            f1735a.put("KeyTrigger", KeyTrigger.class.getConstructor(new Class[0]));
        } catch (NoSuchMethodException e) {
            Log.e("KeyFrames", "unable to load", e);
        }
    }

    public KeyFrames(Context context, XmlPullParser xmlPullParser) {
        Exception e;
        Key newInstance;
        Key key = null;
        try {
            int eventType = xmlPullParser.getEventType();
            while (eventType != 1) {
                if (eventType != 0) {
                    if (eventType == 2) {
                        String name = xmlPullParser.getName();
                        if (f1735a.containsKey(name)) {
                            try {
                                newInstance = f1735a.get(name).newInstance(new Object[0]);
                            } catch (Exception e2) {
                                e = e2;
                            }
                            try {
                                newInstance.mo41227a(context, Xml.asAttributeSet(xmlPullParser));
                                m41268a(newInstance);
                                key = newInstance;
                            } catch (Exception e3) {
                                e = e3;
                                key = newInstance;
                                Log.e("KeyFrames", "unable to create ", e);
                                eventType = xmlPullParser.next();
                            }
                        } else if (!(!name.equalsIgnoreCase("CustomAttribute") || key == null || key.f1670f == null)) {
                            ConstraintAttribute.m40552a(context, xmlPullParser, key.f1670f);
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

    /* renamed from: a */
    public final void m41268a(Key key) {
        if (!this.f1736b.containsKey(Integer.valueOf(key.f1667c))) {
            this.f1736b.put(Integer.valueOf(key.f1667c), new ArrayList<>());
        }
        this.f1736b.get(Integer.valueOf(key.f1667c)).add(key);
    }

    /* renamed from: a */
    public void m41267a(MotionController motionController) {
        ArrayList<Key> arrayList = this.f1736b.get(Integer.valueOf(motionController.f1822b));
        if (arrayList != null) {
            motionController.m41189a(arrayList);
        }
        ArrayList<Key> arrayList2 = this.f1736b.get(-1);
        if (arrayList2 != null) {
            Iterator<Key> it = arrayList2.iterator();
            while (it.hasNext()) {
                Key next = it.next();
                if (next.m41357a(((ConstraintLayout.LayoutParams) motionController.f1821a.getLayoutParams()).f2703V)) {
                    motionController.m41192a(next);
                }
            }
        }
    }
}
