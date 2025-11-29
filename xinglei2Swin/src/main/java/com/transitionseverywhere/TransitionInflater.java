package com.transitionseverywhere;

import android.content.Context;
import android.content.res.Resources.NotFoundException;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.ViewGroup;
import androidx.collection.ArrayMap;
import com.transitionseverywhere.extra.Scale;
import com.transitionseverywhere.extra.TranslationTransition;
import java.io.IOException;
import java.lang.reflect.Constructor;
import org.seamless.xhtml.XHTML.ATTR;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class TransitionInflater {
    private static final Class<?>[] sConstructorSignature = new Class[]{Context.class, AttributeSet.class};
    private static final ArrayMap<String, Constructor> sConstructors = new ArrayMap();
    private Context mContext;

    private TransitionInflater(Context context) {
        this.mContext = context;
    }

    public static TransitionInflater from(Context context) {
        return new TransitionInflater(context);
    }

    public Transition inflateTransition(int i) {
        InflateException inflateException;
        i = this.mContext.getResources().getXml(i);
        try {
            Transition createTransitionFromXml = createTransitionFromXml(i, Xml.asAttributeSet(i), null);
            i.close();
            return createTransitionFromXml;
        } catch (Throwable e) {
            inflateException = new InflateException(e.getMessage());
            inflateException.initCause(e);
            throw inflateException;
        } catch (Throwable e2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(i.getPositionDescription());
            stringBuilder.append(": ");
            stringBuilder.append(e2.getMessage());
            inflateException = new InflateException(stringBuilder.toString());
            inflateException.initCause(e2);
            throw inflateException;
        } catch (Throwable th) {
            i.close();
        }
    }

    public TransitionManager inflateTransitionManager(int i, ViewGroup viewGroup) {
        InflateException inflateException;
        i = this.mContext.getResources().getXml(i);
        try {
            viewGroup = createTransitionManagerFromXml(i, Xml.asAttributeSet(i), viewGroup);
            i.close();
            return viewGroup;
        } catch (ViewGroup viewGroup2) {
            inflateException = new InflateException(viewGroup2.getMessage());
            inflateException.initCause(viewGroup2);
            throw inflateException;
        } catch (ViewGroup viewGroup22) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(i.getPositionDescription());
            stringBuilder.append(": ");
            stringBuilder.append(viewGroup22.getMessage());
            inflateException = new InflateException(stringBuilder.toString());
            inflateException.initCause(viewGroup22);
            throw inflateException;
        } catch (Throwable th) {
            i.close();
        }
    }

    private Transition createTransitionFromXml(XmlPullParser xmlPullParser, AttributeSet attributeSet, Transition transition) throws XmlPullParserException, IOException {
        Transition transition2;
        int depth = xmlPullParser.getDepth();
        TransitionSet transitionSet = transition instanceof TransitionSet ? (TransitionSet) transition : null;
        loop0:
        while (true) {
            transition2 = null;
            while (true) {
                int next = xmlPullParser.next();
                if ((next != 3 || xmlPullParser.getDepth() > depth) && next != 1) {
                    if (next == 2) {
                        String name = xmlPullParser.getName();
                        if ("fade".equals(name)) {
                            transition2 = new Fade(this.mContext, attributeSet);
                        } else if ("changeBounds".equals(name)) {
                            transition2 = new ChangeBounds(this.mContext, attributeSet);
                        } else if ("slide".equals(name)) {
                            transition2 = new Slide(this.mContext, attributeSet);
                        } else if ("explode".equals(name)) {
                            transition2 = new Explode(this.mContext, attributeSet);
                        } else if ("changeImageTransform".equals(name)) {
                            transition2 = new ChangeImageTransform(this.mContext, attributeSet);
                        } else if ("changeTransform".equals(name)) {
                            transition2 = new ChangeTransform(this.mContext, attributeSet);
                        } else if ("changeClipBounds".equals(name)) {
                            transition2 = new ChangeClipBounds(this.mContext, attributeSet);
                        } else if ("autoTransition".equals(name)) {
                            transition2 = new AutoTransition(this.mContext, attributeSet);
                        } else if ("recolor".equals(name)) {
                            transition2 = new Recolor(this.mContext, attributeSet);
                        } else if ("changeScroll".equals(name)) {
                            transition2 = new ChangeScroll(this.mContext, attributeSet);
                        } else if ("transitionSet".equals(name)) {
                            transition2 = new TransitionSet(this.mContext, attributeSet);
                        } else if ("scale".equals(name)) {
                            transition2 = new Scale(this.mContext, attributeSet);
                        } else if ("translation".equals(name)) {
                            transition2 = new TranslationTransition(this.mContext, attributeSet);
                        } else {
                            String str = "transition";
                            if (str.equals(name)) {
                                transition2 = (Transition) createCustom(attributeSet, Transition.class, str);
                            } else if ("targets".equals(name)) {
                                getTargetIds(xmlPullParser, attributeSet, transition);
                            } else if ("arcMotion".equals(name)) {
                                transition.setPathMotion(new ArcMotion(this.mContext, attributeSet));
                            } else {
                                str = "pathMotion";
                                if (str.equals(name)) {
                                    transition.setPathMotion((PathMotion) createCustom(attributeSet, PathMotion.class, str));
                                } else if ("patternPathMotion".equals(name)) {
                                    transition.setPathMotion(new PatternPathMotion(this.mContext, attributeSet));
                                } else {
                                    transition = new StringBuilder();
                                    transition.append("Unknown scene name: ");
                                    transition.append(xmlPullParser.getName());
                                    throw new RuntimeException(transition.toString());
                                }
                            }
                        }
                        if (transition2 == null) {
                            continue;
                        } else {
                            if (!xmlPullParser.isEmptyElementTag()) {
                                createTransitionFromXml(xmlPullParser, attributeSet, transition2);
                            }
                            if (transitionSet != null) {
                                break;
                            } else if (transition != null) {
                                throw new InflateException("Could not add transition to another transition.");
                            }
                        }
                    }
                }
            }
            transitionSet.addTransition(transition2);
        }
        return transition2;
    }

    private Object createCustom(AttributeSet attributeSet, Class cls, String str) {
        StringBuilder stringBuilder;
        String attributeValue = attributeSet.getAttributeValue(null, ATTR.CLASS);
        if (attributeValue != null) {
            try {
                synchronized (sConstructors) {
                    Constructor constructor = (Constructor) sConstructors.get(attributeValue);
                    if (constructor == null) {
                        Class asSubclass = this.mContext.getClassLoader().loadClass(attributeValue).asSubclass(cls);
                        if (asSubclass != null) {
                            constructor = asSubclass.getConstructor(sConstructorSignature);
                            if (!constructor.isAccessible()) {
                                constructor.setAccessible(true);
                            }
                            sConstructors.put(attributeValue, constructor);
                        }
                    }
                    attributeSet = constructor.newInstance(new Object[]{this.mContext, attributeSet});
                }
                return attributeSet;
            } catch (AttributeSet attributeSet2) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("Could not instantiate ");
                stringBuilder.append(cls);
                stringBuilder.append(" class ");
                stringBuilder.append(attributeValue);
                throw new InflateException(stringBuilder.toString(), attributeSet2);
            } catch (AttributeSet attributeSet22) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("Could not instantiate ");
                stringBuilder.append(cls);
                stringBuilder.append(" class ");
                stringBuilder.append(attributeValue);
                throw new InflateException(stringBuilder.toString(), attributeSet22);
            } catch (AttributeSet attributeSet222) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("Could not instantiate ");
                stringBuilder.append(cls);
                stringBuilder.append(" class ");
                stringBuilder.append(attributeValue);
                throw new InflateException(stringBuilder.toString(), attributeSet222);
            } catch (AttributeSet attributeSet2222) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("Could not instantiate ");
                stringBuilder.append(cls);
                stringBuilder.append(" class ");
                stringBuilder.append(attributeValue);
                throw new InflateException(stringBuilder.toString(), attributeSet2222);
            } catch (AttributeSet attributeSet22222) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("Could not instantiate ");
                stringBuilder.append(cls);
                stringBuilder.append(" class ");
                stringBuilder.append(attributeValue);
                throw new InflateException(stringBuilder.toString(), attributeSet22222);
            }
        }
        cls = new StringBuilder();
        cls.append(str);
        cls.append(" tag must have a 'class' attribute");
        throw new InflateException(cls.toString());
    }

    private void getTargetIds(XmlPullParser xmlPullParser, AttributeSet attributeSet, Transition transition) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth();
        while (true) {
            int next = xmlPullParser.next();
            if ((next == 3 && xmlPullParser.getDepth() <= depth) || next == 1) {
                return;
            }
            if (next == 2) {
                if (xmlPullParser.getName().equals("target")) {
                    TypedArray obtainStyledAttributes = this.mContext.obtainStyledAttributes(attributeSet, R.styleable.TransitionTarget);
                    int resourceId = obtainStyledAttributes.getResourceId(R.styleable.TransitionTarget_targetId, 0);
                    if (resourceId != 0) {
                        transition.addTarget(resourceId);
                    } else {
                        resourceId = obtainStyledAttributes.getResourceId(R.styleable.TransitionTarget_excludeId, 0);
                        if (resourceId != 0) {
                            transition.excludeTarget(resourceId, true);
                        } else {
                            String string = obtainStyledAttributes.getString(R.styleable.TransitionTarget_targetName);
                            if (string != null) {
                                transition.addTarget(string);
                            } else {
                                string = obtainStyledAttributes.getString(R.styleable.TransitionTarget_excludeName);
                                if (string != null) {
                                    transition.excludeTarget(string, true);
                                } else {
                                    string = obtainStyledAttributes.getString(R.styleable.TransitionTarget_excludeClass);
                                    if (string != null) {
                                        try {
                                            transition.excludeTarget(Class.forName(string), true);
                                        } catch (XmlPullParser xmlPullParser2) {
                                            transition = new StringBuilder();
                                            transition.append("Could not create ");
                                            transition.append(string);
                                            throw new RuntimeException(transition.toString(), xmlPullParser2);
                                        }
                                    }
                                    string = obtainStyledAttributes.getString(R.styleable.TransitionTarget_targetClass);
                                    if (string != null) {
                                        transition.addTarget(Class.forName(string));
                                    }
                                }
                            }
                        }
                    }
                    obtainStyledAttributes.recycle();
                } else {
                    transition = new StringBuilder();
                    transition.append("Unknown scene name: ");
                    transition.append(xmlPullParser2.getName());
                    throw new RuntimeException(transition.toString());
                }
            }
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.transitionseverywhere.TransitionManager createTransitionManagerFromXml(org.xmlpull.v1.XmlPullParser r5, android.util.AttributeSet r6, android.view.ViewGroup r7) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
        r4 = this;
        r0 = r5.getDepth();
        r1 = 0;
    L_0x0005:
        r2 = r5.next();
        r3 = 3;
        if (r2 != r3) goto L_0x0012;
    L_0x000c:
        r3 = r5.getDepth();
        if (r3 <= r0) goto L_0x0054;
    L_0x0012:
        r3 = 1;
        if (r2 == r3) goto L_0x0054;
    L_0x0015:
        r3 = 2;
        if (r2 == r3) goto L_0x0019;
    L_0x0018:
        goto L_0x0005;
    L_0x0019:
        r2 = r5.getName();
        r3 = "transitionManager";
        r3 = r2.equals(r3);
        if (r3 == 0) goto L_0x002b;
    L_0x0025:
        r1 = new com.transitionseverywhere.TransitionManager;
        r1.<init>();
        goto L_0x0005;
    L_0x002b:
        r3 = "transition";
        r2 = r2.equals(r3);
        if (r2 == 0) goto L_0x0039;
    L_0x0033:
        if (r1 == 0) goto L_0x0039;
    L_0x0035:
        r4.loadTransition(r6, r7, r1);
        goto L_0x0005;
    L_0x0039:
        r6 = new java.lang.RuntimeException;
        r7 = new java.lang.StringBuilder;
        r7.<init>();
        r0 = "Unknown scene name: ";
        r7.append(r0);
        r5 = r5.getName();
        r7.append(r5);
        r5 = r7.toString();
        r6.<init>(r5);
        throw r6;
    L_0x0054:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transitionseverywhere.TransitionInflater.createTransitionManagerFromXml(org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.view.ViewGroup):com.transitionseverywhere.TransitionManager");
    }

    private void loadTransition(AttributeSet attributeSet, ViewGroup viewGroup, TransitionManager transitionManager) throws NotFoundException {
        Scene scene;
        attributeSet = this.mContext.obtainStyledAttributes(attributeSet, R.styleable.TransitionManager);
        int resourceId = attributeSet.getResourceId(R.styleable.TransitionManager_transition, -1);
        int resourceId2 = attributeSet.getResourceId(R.styleable.TransitionManager_fromScene, -1);
        Scene scene2 = null;
        if (resourceId2 < 0) {
            scene = null;
        } else {
            scene = Scene.getSceneForLayout(viewGroup, resourceId2, this.mContext);
        }
        int resourceId3 = attributeSet.getResourceId(R.styleable.TransitionManager_toScene, -1);
        if (resourceId3 >= 0) {
            scene2 = Scene.getSceneForLayout(viewGroup, resourceId3, this.mContext);
        }
        if (resourceId >= 0) {
            viewGroup = inflateTransition(resourceId);
            if (viewGroup != null) {
                if (scene2 == null) {
                    viewGroup = new StringBuilder();
                    viewGroup.append("No toScene for transition ID ");
                    viewGroup.append(resourceId);
                    throw new RuntimeException(viewGroup.toString());
                } else if (scene == null) {
                    transitionManager.setTransition(scene2, viewGroup);
                } else {
                    transitionManager.setTransition(scene, scene2, viewGroup);
                }
            }
        }
        attributeSet.recycle();
    }
}
