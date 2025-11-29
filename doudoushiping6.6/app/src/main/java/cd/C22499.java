package cd;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.p019v4.content.res.ResourcesCompat;
import android.support.p019v4.content.res.TypedArrayUtils;
import android.support.p019v4.graphics.drawable.DrawableCompat;
import android.support.p019v4.util.ArrayMap;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̗̗̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22499 extends AbstractC22373 implements AbstractC22486 {
    private static final String LOGTAG = "AnimatedVDCompat";

    /* renamed from: ̖̖̗̙̙̙  reason: not valid java name and contains not printable characters */
    private static final String f68307 = "animated-vector";

    /* renamed from: ̙̙̖̖̗̗  reason: not valid java name and contains not printable characters */
    private static final String f68308 = "target";

    /* renamed from: ̙̙̙̖̗̙  reason: not valid java name and contains not printable characters */
    private static final boolean f68309 = false;
    private Context mContext;

    /* renamed from: ̖̙̙̙̗̗  reason: not valid java name and contains not printable characters */
    final Drawable.Callback f68310;

    /* renamed from: ̙̖̖̗̖̗  reason: not valid java name and contains not printable characters */
    C22508 f68311;

    /* renamed from: ̙̖̖̙̗̖  reason: not valid java name and contains not printable characters */
    private Animator.AnimatorListener f68312;

    /* renamed from: ̙̖̙̖̗̖  reason: not valid java name and contains not printable characters */
    private C22512 f68313;

    /* renamed from: ̙̖̙̗̖̗  reason: not valid java name and contains not printable characters */
    private ArrayList<AbstractC22482> f68314;

    /* renamed from: ̙̙̙̖̗̗  reason: not valid java name and contains not printable characters */
    private ArgbEvaluator f68315;

    @Override // cd.AbstractC22373, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // cd.AbstractC22373, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ ColorFilter getColorFilter() {
        return super.getColorFilter();
    }

    @Override // cd.AbstractC22373, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // cd.AbstractC22373, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // cd.AbstractC22373, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // cd.AbstractC22373, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // cd.AbstractC22373, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // cd.AbstractC22373, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // cd.AbstractC22373, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // cd.AbstractC22373, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i) {
        super.setChangingConfigurations(i);
    }

    @Override // cd.AbstractC22373, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i, PorterDuff.Mode mode) {
        super.setColorFilter(i, mode);
    }

    @Override // cd.AbstractC22373, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z) {
        super.setFilterBitmap(z);
    }

    @Override // cd.AbstractC22373, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
        super.setHotspot(f, f2);
    }

    @Override // cd.AbstractC22373, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // cd.AbstractC22373, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22499() {
        this(null, null, null);
    }

    private C22499(@AbstractC22926 Context context) {
        this(context, null, null);
    }

    private C22499(@AbstractC22926 Context context, @AbstractC22926 C22512 r4, @AbstractC22926 Resources resources) {
        this.f68315 = null;
        this.f68312 = null;
        this.f68314 = null;
        this.f68310 = new C22495(this);
        this.mContext = context;
        if (r4 != null) {
            this.f68313 = r4;
        } else {
            this.f68313 = new C22512(context, r4, this.f68310, resources);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (this.f67949 != null) {
            this.f67949.mutate();
        }
        return this;
    }

    @AbstractC22926
    /* renamed from: ̗̙ */
    public static C22499 m69360(@AbstractC22905 Context context, @AbstractC22481 int i) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            C22499 r0 = new C22499(context);
            r0.f67949 = ResourcesCompat.getDrawable(context.getResources(), i, context.getTheme());
            r0.f67949.setCallback(r0.f68310);
            r0.f68311 = new C22508(r0.f67949.getConstantState());
            return r0;
        }
        try {
            XmlResourceParser xml = context.getResources().getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            while (true) {
                next = xml.next();
                if (next == 2 || next == 1) {
                    break;
                }
            }
            if (next == 2) {
                return m69367(context, context.getResources(), xml, asAttributeSet, context.getTheme());
            }
            throw new XmlPullParserException(CryptoBox.decrypt("A3A47BA375F60D4B271B98BD4812F1686BB4F48219A19A86"));
        } catch (IOException e) {
            Log.e(CryptoBox.decrypt("031CDAA5CC2AE80FA5BEA4C7B4D21EECBFF4900BA6EBDDBB"), CryptoBox.decrypt("E015949C4BC22D57C2BA2421BB0134EF"), e);
            return null;
        } catch (XmlPullParserException e2) {
            Log.e(CryptoBox.decrypt("031CDAA5CC2AE80FA5BEA4C7B4D21EECBFF4900BA6EBDDBB"), CryptoBox.decrypt("E015949C4BC22D57C2BA2421BB0134EF"), e2);
            return null;
        }
    }

    /* renamed from: ̗ */
    public static C22499 m69367(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        C22499 r0 = new C22499(context);
        r0.inflate(resources, xmlPullParser, attributeSet, theme);
        return r0;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f67949 == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new C22508(this.f67949.getConstantState());
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        if (this.f67949 != null) {
            return this.f67949.getChangingConfigurations();
        }
        return super.getChangingConfigurations() | this.f68313.mChangingConfigurations;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f67949 != null) {
            this.f67949.draw(canvas);
            return;
        }
        this.f68313.f68340.draw(canvas);
        if (this.f68313.f68339.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // cd.AbstractC22373, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        if (this.f67949 != null) {
            this.f67949.setBounds(rect);
        } else {
            this.f68313.f68340.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        if (this.f67949 != null) {
            return this.f67949.setState(iArr);
        }
        return this.f68313.f68340.setState(iArr);
    }

    @Override // cd.AbstractC22373, android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        if (this.f67949 != null) {
            return this.f67949.setLevel(i);
        }
        return this.f68313.f68340.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        if (this.f67949 != null) {
            return DrawableCompat.getAlpha(this.f67949);
        }
        return this.f68313.f68340.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.f67949 != null) {
            this.f67949.setAlpha(i);
        } else {
            this.f68313.f68340.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f67949 != null) {
            this.f67949.setColorFilter(colorFilter);
        } else {
            this.f68313.f68340.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable, android.support.p019v4.graphics.drawable.TintAwareDrawable
    public void setTint(int i) {
        if (this.f67949 != null) {
            DrawableCompat.setTint(this.f67949, i);
        } else {
            this.f68313.f68340.setTint(i);
        }
    }

    @Override // android.graphics.drawable.Drawable, android.support.p019v4.graphics.drawable.TintAwareDrawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.f67949 != null) {
            DrawableCompat.setTintList(this.f67949, colorStateList);
        } else {
            this.f68313.f68340.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable, android.support.p019v4.graphics.drawable.TintAwareDrawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.f67949 != null) {
            DrawableCompat.setTintMode(this.f67949, mode);
        } else {
            this.f68313.f68340.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        if (this.f67949 != null) {
            return this.f67949.setVisible(z, z2);
        }
        this.f68313.f68340.setVisible(z, z2);
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (this.f67949 != null) {
            return this.f67949.isStateful();
        }
        return this.f68313.f68340.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        if (this.f67949 != null) {
            return this.f67949.getOpacity();
        }
        return this.f68313.f68340.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f67949 != null) {
            return this.f67949.getIntrinsicWidth();
        }
        return this.f68313.f68340.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f67949 != null) {
            return this.f67949.getIntrinsicHeight();
        }
        return this.f68313.f68340.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        if (this.f67949 != null) {
            return DrawableCompat.isAutoMirrored(this.f67949);
        }
        return this.f68313.f68340.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        if (this.f67949 != null) {
            DrawableCompat.setAutoMirrored(this.f67949, z);
        } else {
            this.f68313.f68340.setAutoMirrored(z);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        if (this.f67949 != null) {
            DrawableCompat.inflate(this.f67949, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (CryptoBox.decrypt("D4ACF6AC2BEB77F407EAFBCA7D0839CD").equals(name)) {
                    TypedArray obtainAttributes = TypedArrayUtils.obtainAttributes(resources, theme, attributeSet, C22490.f68280);
                    int resourceId = obtainAttributes.getResourceId(0, 0);
                    if (resourceId != 0) {
                        C22369 r3 = C22369.m69609(resources, resourceId, theme);
                        r3.m69605(false);
                        r3.setCallback(this.f68310);
                        if (this.f68313.f68340 != null) {
                            this.f68313.f68340.setCallback(null);
                        }
                        this.f68313.f68340 = r3;
                    }
                    obtainAttributes.recycle();
                } else if (CryptoBox.decrypt("7A3EC9F1FF9F8242").equals(name)) {
                    TypedArray obtainAttributes2 = resources.obtainAttributes(attributeSet, C22490.f68227);
                    String string = obtainAttributes2.getString(0);
                    int resourceId2 = obtainAttributes2.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.mContext;
                        if (context != null) {
                            m69361(string, C22525.loadAnimator(context, resourceId2));
                        } else {
                            obtainAttributes2.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                    }
                    obtainAttributes2.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        this.f68313.m72912();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }

    @Override // cd.AbstractC22373, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        if (this.f67949 != null) {
            DrawableCompat.applyTheme(this.f67949, theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        if (this.f67949 != null) {
            return DrawableCompat.canApplyTheme(this.f67949);
        }
        return false;
    }

    /* renamed from: ̗ */
    private void m69368(Animator animator) {
        ArrayList<Animator> childAnimations;
        if ((animator instanceof AnimatorSet) && (childAnimations = ((AnimatorSet) animator).getChildAnimations()) != null) {
            for (int i = 0; i < childAnimations.size(); i++) {
                m69368(childAnimations.get(i));
            }
        }
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            String propertyName = objectAnimator.getPropertyName();
            if (CryptoBox.decrypt("C688427F6FFADFCAE1C5DAD69CE03173").equals(propertyName) || CryptoBox.decrypt("13C5EEEC2A2593437DAD03E11B8387C9").equals(propertyName)) {
                if (this.f68315 == null) {
                    this.f68315 = new ArgbEvaluator();
                }
                objectAnimator.setEvaluator(this.f68315);
            }
        }
    }

    /* renamed from: ̗ */
    private void m69361(String str, Animator animator) {
        ArrayList arrayList;
        ArrayList arrayList2;
        animator.setTarget(this.f68313.f68340.m72672(str));
        if (Build.VERSION.SDK_INT < 21) {
            m69368(animator);
        }
        arrayList = this.f68313.f68342;
        if (arrayList == null) {
            this.f68313.f68342 = new ArrayList();
            this.f68313.f68341 = new ArrayMap<>();
        }
        arrayList2 = this.f68313.f68342;
        arrayList2.add(animator);
        this.f68313.f68341.put(animator, str);
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        if (this.f67949 != null) {
            return ((AnimatedVectorDrawable) this.f67949).isRunning();
        }
        return this.f68313.f68339.isRunning();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.f67949 != null) {
            ((AnimatedVectorDrawable) this.f67949).start();
        } else if (!this.f68313.f68339.isStarted()) {
            this.f68313.f68339.start();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.f67949 != null) {
            ((AnimatedVectorDrawable) this.f67949).stop();
        } else {
            this.f68313.f68339.end();
        }
    }

    @AbstractC22935(23)
    /* renamed from: ̗ */
    private static boolean m69366(AnimatedVectorDrawable animatedVectorDrawable, AbstractC22482 r1) {
        return animatedVectorDrawable.unregisterAnimationCallback(r1.m72869());
    }

    @Override // cd.AbstractC22486
    /* renamed from: ̗ */
    public void mo69363(@AbstractC22905 AbstractC22482 r2) {
        if (this.f67949 != null) {
            m69371((AnimatedVectorDrawable) this.f67949, r2);
        } else if (r2 != null) {
            if (this.f68314 == null) {
                this.f68314 = new ArrayList<>();
            }
            if (!this.f68314.contains(r2)) {
                this.f68314.add(r2);
                if (this.f68312 == null) {
                    this.f68312 = new C22516(this);
                }
                this.f68313.f68339.addListener(this.f68312);
            }
        }
    }

    @AbstractC22935(23)
    /* renamed from: ̖ */
    private static void m69371(@AbstractC22905 AnimatedVectorDrawable animatedVectorDrawable, @AbstractC22905 AbstractC22482 r1) {
        animatedVectorDrawable.registerAnimationCallback(r1.m72869());
    }

    /* renamed from: ̖̖̙̖̖  reason: not valid java name and contains not printable characters */
    private void m72895() {
        if (this.f68312 != null) {
            this.f68313.f68339.removeListener(this.f68312);
            this.f68312 = null;
        }
    }

    @Override // cd.AbstractC22486
    /* renamed from: ̖ */
    public boolean mo69369(@AbstractC22905 AbstractC22482 r2) {
        if (this.f67949 != null) {
            m69366((AnimatedVectorDrawable) this.f67949, r2);
        }
        ArrayList<AbstractC22482> arrayList = this.f68314;
        if (arrayList == null || r2 == null) {
            return false;
        }
        boolean remove = arrayList.remove(r2);
        if (this.f68314.size() == 0) {
            m72895();
        }
        return remove;
    }

    @Override // cd.AbstractC22486
    public void clearAnimationCallbacks() {
        if (this.f67949 != null) {
            ((AnimatedVectorDrawable) this.f67949).clearAnimationCallbacks();
            return;
        }
        m72895();
        ArrayList<AbstractC22482> arrayList = this.f68314;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    /* renamed from: ̗ */
    public static void m69364(Drawable drawable, AbstractC22482 r3) {
        if (drawable != null && r3 != null && (drawable instanceof Animatable)) {
            if (Build.VERSION.SDK_INT >= 24) {
                m69371((AnimatedVectorDrawable) drawable, r3);
            } else {
                ((C22499) drawable).mo69363(r3);
            }
        }
    }

    /* renamed from: ̖ */
    public static boolean m69370(Drawable drawable, AbstractC22482 r3) {
        if (drawable == null || r3 == null || !(drawable instanceof Animatable)) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            return m69366((AnimatedVectorDrawable) drawable, r3);
        }
        return ((C22499) drawable).mo69369(r3);
    }

    /* renamed from: ̗ */
    public static void m69365(Drawable drawable) {
        if (drawable != null && (drawable instanceof Animatable)) {
            if (Build.VERSION.SDK_INT >= 24) {
                ((AnimatedVectorDrawable) drawable).clearAnimationCallbacks();
            } else {
                ((C22499) drawable).clearAnimationCallbacks();
            }
        }
    }
}
