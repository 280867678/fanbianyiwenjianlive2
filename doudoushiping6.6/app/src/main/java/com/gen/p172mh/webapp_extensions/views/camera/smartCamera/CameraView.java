package com.gen.p172mh.webapp_extensions.views.camera.smartCamera;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.view.ViewCompat;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.gen.p172mh.webapp_extensions.views.camera.smartCamera.AbstractC5540a;
import com.gen.p172mh.webapp_extensions.views.camera.smartCamera.p179a.C5542a;
import com.gen.p172mh.webapp_extensions.views.camera.smartCamera.p179a.C5546b;
import com.gen.p172mh.webapp_extensions.views.camera.smartCamera.p179a.C5548c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* renamed from: com.gen.mh.webapp_extensions.views.camera.smartCamera.CameraView */
/* loaded from: classes4.dex */
public class CameraView extends FrameLayout {

    /* renamed from: b */
    static final /* synthetic */ boolean f16108b = !CameraView.class.desiredAssertionStatus();

    /* renamed from: a */
    AbstractC5540a f16109a;

    /* renamed from: c */
    private final C5539b f16110c;

    /* renamed from: d */
    private boolean f16111d;

    /* renamed from: e */
    private final AbstractC5551c f16112e;

    /* renamed from: com.gen.mh.webapp_extensions.views.camera.smartCamera.CameraView$a */
    /* loaded from: classes4.dex */
    public static abstract class AbstractC5538a {
        /* renamed from: a */
        public void mo51955a(CameraView cameraView) {
        }

        /* renamed from: a */
        public void mo51954a(CameraView cameraView, byte[] bArr) {
        }

        /* renamed from: b */
        public void mo51953b(CameraView cameraView) {
        }
    }

    public CameraView(Context context) {
        this(context, null);
    }

    public CameraView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CameraView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        if (isInEditMode()) {
            this.f16110c = null;
            this.f16112e = null;
            return;
        }
        AbstractC5553d a = m51963a(context);
        this.f16110c = new C5539b();
        this.f16109a = new C5542a(this.f16110c, a);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5201R.styleable.CameraView, i, C5201R.style.Widget_CameraView);
        this.f16111d = obtainStyledAttributes.getBoolean(C5201R.styleable.CameraView_android_adjustViewBounds, false);
        setFacing(obtainStyledAttributes.getInt(C5201R.styleable.CameraView_facing, 0));
        String string = obtainStyledAttributes.getString(C5201R.styleable.CameraView_aspectRatio);
        if (string != null) {
            setAspectRatio(AspectRatio.m51975a(string));
        } else {
            setAspectRatio(AbstractC5550b.f16145a);
        }
        setAutoFocus(obtainStyledAttributes.getBoolean(C5201R.styleable.CameraView_autoFocus, true));
        setFlash(obtainStyledAttributes.getInt(C5201R.styleable.CameraView_flash, 3));
        obtainStyledAttributes.recycle();
        this.f16112e = new AbstractC5551c(context) { // from class: com.gen.mh.webapp_extensions.views.camera.smartCamera.CameraView.1
            @Override // com.gen.p172mh.webapp_extensions.views.camera.smartCamera.AbstractC5551c
            /* renamed from: a */
            public void mo51911a(int i2) {
                CameraView.this.f16109a.mo51936c(i2);
            }
        };
    }

    @AbstractC0208af
    /* renamed from: a */
    private AbstractC5553d m51963a(Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            return new C5546b(context, this);
        }
        return new C5548c(context, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!isInEditMode()) {
            this.f16112e.m51910a(ViewCompat.getDisplay(this));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        if (!isInEditMode()) {
            this.f16112e.m51912a();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (isInEditMode()) {
            super.onMeasure(i, i2);
            return;
        }
        if (!this.f16111d) {
            super.onMeasure(i, i2);
        } else if (!m51960c()) {
            this.f16110c.m51951c();
            super.onMeasure(i, i2);
            return;
        } else {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            if (mode == 1073741824 && mode2 != 1073741824) {
                AspectRatio aspectRatio = getAspectRatio();
                if (f16108b || aspectRatio != null) {
                    int size = (int) (View.MeasureSpec.getSize(i) * aspectRatio.m51972c());
                    if (mode2 == Integer.MIN_VALUE) {
                        size = Math.min(size, View.MeasureSpec.getSize(i2));
                    }
                    super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
                } else {
                    throw new AssertionError();
                }
            } else if (mode == 1073741824 || mode2 != 1073741824) {
                super.onMeasure(i, i2);
            } else {
                AspectRatio aspectRatio2 = getAspectRatio();
                if (f16108b || aspectRatio2 != null) {
                    int size2 = (int) (View.MeasureSpec.getSize(i2) * aspectRatio2.m51972c());
                    if (mode == Integer.MIN_VALUE) {
                        size2 = Math.min(size2, View.MeasureSpec.getSize(i));
                    }
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(size2, 1073741824), i2);
                } else {
                    throw new AssertionError();
                }
            }
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        AspectRatio aspectRatio3 = getAspectRatio();
        if (this.f16112e.m51909b() % 180 == 0) {
            aspectRatio3 = aspectRatio3.m51971d();
        }
        if (!f16108b && aspectRatio3 == null) {
            throw new AssertionError();
        } else if (measuredHeight < (aspectRatio3.m51974b() * measuredWidth) / aspectRatio3.m51979a()) {
            this.f16109a.m51950a().measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec((measuredWidth * aspectRatio3.m51974b()) / aspectRatio3.m51979a(), 1073741824));
        } else {
            this.f16109a.m51950a().measure(View.MeasureSpec.makeMeasureSpec((aspectRatio3.m51979a() * measuredHeight) / aspectRatio3.m51974b(), 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f16114a = getFacing();
        savedState.f16115b = getAspectRatio();
        savedState.f16116c = getAutoFocus();
        savedState.f16117d = getFlash();
        return savedState;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setFacing(savedState.f16114a);
        setAspectRatio(savedState.f16115b);
        setAutoFocus(savedState.f16116c);
        setFlash(savedState.f16117d);
    }

    /* renamed from: a */
    public void m51964a() {
        if (!this.f16109a.mo51941b()) {
            Parcelable onSaveInstanceState = onSaveInstanceState();
            this.f16109a = new C5542a(this.f16110c, m51963a(getContext()));
            onRestoreInstanceState(onSaveInstanceState);
            this.f16109a.mo51941b();
        }
    }

    /* renamed from: b */
    public void m51961b() {
        this.f16109a.mo51937c();
    }

    /* renamed from: c */
    public boolean m51960c() {
        return this.f16109a.mo51935d();
    }

    /* renamed from: a */
    public void m51962a(@AbstractC0208af AbstractC5538a aVar) {
        this.f16110c.m51952a(aVar);
    }

    public void setAdjustViewBounds(boolean z) {
        if (this.f16111d != z) {
            this.f16111d = z;
            requestLayout();
        }
    }

    public boolean getAdjustViewBounds() {
        return this.f16111d;
    }

    public void setFacing(int i) {
        this.f16109a.mo51948a(i);
    }

    public int getFacing() {
        return this.f16109a.mo51933e();
    }

    public Set<AspectRatio> getSupportedAspectRatios() {
        return this.f16109a.mo51931f();
    }

    public void setAspectRatio(@AbstractC0208af AspectRatio aspectRatio) {
        if (this.f16109a.mo51947a(aspectRatio)) {
            requestLayout();
        }
    }

    @AbstractC0209ag
    public AspectRatio getAspectRatio() {
        return this.f16109a.mo51929g();
    }

    public void setAutoFocus(boolean z) {
        this.f16109a.mo51944a(z);
    }

    public boolean getAutoFocus() {
        return this.f16109a.mo51927h();
    }

    public void setFlash(int i) {
        this.f16109a.mo51940b(i);
    }

    public int getFlash() {
        return this.f16109a.mo51926i();
    }

    /* renamed from: d */
    public void m51959d() {
        this.f16109a.mo51925j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.gen.mh.webapp_extensions.views.camera.smartCamera.CameraView$b */
    /* loaded from: classes4.dex */
    public class C5539b implements AbstractC5540a.AbstractC5541a {

        /* renamed from: b */
        private final ArrayList<AbstractC5538a> f16119b = new ArrayList<>();

        /* renamed from: c */
        private boolean f16120c;

        C5539b() {
        }

        /* renamed from: a */
        public void m51952a(AbstractC5538a aVar) {
            this.f16119b.add(aVar);
        }

        @Override // com.gen.p172mh.webapp_extensions.views.camera.smartCamera.AbstractC5540a.AbstractC5541a
        /* renamed from: a */
        public void mo51949a() {
            if (this.f16120c) {
                this.f16120c = false;
                CameraView.this.requestLayout();
            }
            Iterator<AbstractC5538a> it2 = this.f16119b.iterator();
            while (it2.hasNext()) {
                it2.next().mo51955a(CameraView.this);
            }
        }

        @Override // com.gen.p172mh.webapp_extensions.views.camera.smartCamera.AbstractC5540a.AbstractC5541a
        /* renamed from: b */
        public void mo51942b() {
            Iterator<AbstractC5538a> it2 = this.f16119b.iterator();
            while (it2.hasNext()) {
                it2.next().mo51953b(CameraView.this);
            }
        }

        @Override // com.gen.p172mh.webapp_extensions.views.camera.smartCamera.AbstractC5540a.AbstractC5541a
        /* renamed from: a */
        public void mo51943a(byte[] bArr) {
            Iterator<AbstractC5538a> it2 = this.f16119b.iterator();
            while (it2.hasNext()) {
                it2.next().mo51954a(CameraView.this, bArr);
            }
        }

        /* renamed from: c */
        public void m51951c() {
            this.f16120c = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.gen.mh.webapp_extensions.views.camera.smartCamera.CameraView$SavedState */
    /* loaded from: classes4.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: com.gen.mh.webapp_extensions.views.camera.smartCamera.CameraView.SavedState.1
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return createFromParcel(parcel, null);
            }

            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            /* renamed from: a */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };

        /* renamed from: a */
        int f16114a;

        /* renamed from: b */
        AspectRatio f16115b;

        /* renamed from: c */
        boolean f16116c;

        /* renamed from: d */
        int f16117d;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel);
            this.f16114a = parcel.readInt();
            this.f16115b = (AspectRatio) parcel.readParcelable(classLoader);
            this.f16116c = parcel.readByte() != 0;
            this.f16117d = parcel.readInt();
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f16114a);
            parcel.writeParcelable(this.f16115b, 0);
            parcel.writeByte(this.f16116c ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.f16117d);
        }
    }
}
