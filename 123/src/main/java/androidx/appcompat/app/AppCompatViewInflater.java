package androidx.appcompat.app;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.View.OnClickListener;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.R;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatCheckedTextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.appcompat.widget.AppCompatRatingBar;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.AppCompatToggleButton;
import androidx.appcompat.widget.TintContextWrapper;
import androidx.collection.SimpleArrayMap;
import androidx.core.view.ViewCompat;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

public class AppCompatViewInflater {
    private static final String LOG_TAG = "AppCompatViewInflater";
    private static final String[] sClassPrefixList = new String[]{"android.widget.", "android.view.", "android.webkit."};
    private static final SimpleArrayMap<String, Constructor<? extends View>> sConstructorMap = new SimpleArrayMap();
    private static final Class<?>[] sConstructorSignature = new Class[]{Context.class, AttributeSet.class};
    private static final int[] sOnClickAttrs = new int[]{16843375};
    private final Object[] mConstructorArgs = new Object[2];

    private static class DeclaredOnClickListener implements OnClickListener {
        private final View mHostView;
        private final String mMethodName;
        private Context mResolvedContext;
        private Method mResolvedMethod;

        private void resolveMethod(@androidx.annotation.Nullable android.content.Context r1) {
            /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception in method: androidx.appcompat.app.AppCompatViewInflater.DeclaredOnClickListener.resolveMethod(android.content.Context):void
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:256)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:306)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler$1.run(JadxDecompiler.java:199)
Caused by: java.lang.NullPointerException
	at jadx.core.dex.nodes.MethodNode.initTryCatches(MethodNode.java:305)
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:105)
	... 6 more
*/
            /*
            r0 = this;
            if (r6 == 0) goto L_0x002f;
            r0 = r6.isRestricted();
            if (r0 != 0) goto L_0x0022;
            r0 = r6.getClass();
            r1 = r5.mMethodName;
            r2 = 1;
            r2 = new java.lang.Class[r2];
            r3 = 0;
            r4 = android.view.View.class;
            r2[r3] = r4;
            r0 = r0.getMethod(r1, r2);
            if (r0 == 0) goto L_0x0022;
            r5.mResolvedMethod = r0;
            r5.mResolvedContext = r6;
            return;
            r0 = r6 instanceof android.content.ContextWrapper;
            if (r0 == 0) goto L_0x002d;
            r6 = (android.content.ContextWrapper) r6;
            r6 = r6.getBaseContext();
            goto L_0x0000;
            r6 = 0;
            goto L_0x0000;
            r6 = r5.mHostView;
            r6 = r6.getId();
            r0 = -1;
            if (r6 != r0) goto L_0x003b;
            r6 = "";
            goto L_0x005f;
            r0 = new java.lang.StringBuilder;
            r0.<init>();
            r1 = " with id '";
            r0.append(r1);
            r1 = r5.mHostView;
            r1 = r1.getContext();
            r1 = r1.getResources();
            r6 = r1.getResourceEntryName(r6);
            r0.append(r6);
            r6 = "'";
            r0.append(r6);
            r6 = r0.toString();
            r0 = new java.lang.IllegalStateException;
            r1 = new java.lang.StringBuilder;
            r1.<init>();
            r2 = "Could not find method ";
            r1.append(r2);
            r2 = r5.mMethodName;
            r1.append(r2);
            r2 = "(View) in a parent or ancestor Context for android:onClick attribute defined on view ";
            r1.append(r2);
            r2 = r5.mHostView;
            r2 = r2.getClass();
            r1.append(r2);
            r1.append(r6);
            r6 = r1.toString();
            r0.<init>(r6);
            goto L_0x008a;
            throw r0;
            goto L_0x0089;
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatViewInflater.DeclaredOnClickListener.resolveMethod(android.content.Context):void");
        }

        public DeclaredOnClickListener(@NonNull View view, @NonNull String str) {
            this.mHostView = view;
            this.mMethodName = str;
        }

        public void onClick(@NonNull View view) {
            if (this.mResolvedMethod == null) {
                resolveMethod(this.mHostView.getContext());
            }
            try {
                this.mResolvedMethod.invoke(this.mResolvedContext, new Object[]{view});
            } catch (View view2) {
                throw new IllegalStateException("Could not execute non-public method for android:onClick", view2);
            } catch (View view22) {
                throw new IllegalStateException("Could not execute method for android:onClick", view22);
            }
        }
    }

    @Nullable
    protected View createView(Context context, String str, AttributeSet attributeSet) {
        return null;
    }

    final View createView(View view, String str, @NonNull Context context, @NonNull AttributeSet attributeSet, boolean z, boolean z2, boolean z3, boolean z4) {
        Context context2 = (!z || view == null) ? context : view.getContext();
        if (z2 || z3) {
            context2 = themifyContext(context2, attributeSet, z2, z3);
        }
        if (z4) {
            context2 = TintContextWrapper.wrap(context2);
        }
        z = true;
        switch (str.hashCode()) {
            case true:
                if (str.equals("RatingBar")) {
                    z = true;
                    break;
                }
                break;
            case true:
                if (str.equals("CheckedTextView")) {
                    z = true;
                    break;
                }
                break;
            case true:
                if (str.equals("MultiAutoCompleteTextView")) {
                    z = true;
                    break;
                }
                break;
            case true:
                if (str.equals("TextView")) {
                    z = false;
                    break;
                }
                break;
            case true:
                if (str.equals("ImageButton")) {
                    z = true;
                    break;
                }
                break;
            case true:
                if (str.equals("SeekBar")) {
                    z = true;
                    break;
                }
                break;
            case true:
                if (str.equals("Spinner")) {
                    z = true;
                    break;
                }
                break;
            case true:
                if (str.equals("RadioButton")) {
                    z = true;
                    break;
                }
                break;
            case true:
                if (str.equals("ToggleButton")) {
                    z = true;
                    break;
                }
                break;
            case true:
                if (str.equals("ImageView")) {
                    z = true;
                    break;
                }
                break;
            case true:
                if (str.equals("AutoCompleteTextView")) {
                    z = true;
                    break;
                }
                break;
            case true:
                if (str.equals("CheckBox")) {
                    z = true;
                    break;
                }
                break;
            case true:
                if (str.equals("EditText")) {
                    z = true;
                    break;
                }
                break;
            case true:
                if (str.equals("Button")) {
                    z = true;
                    break;
                }
                break;
            default:
                break;
        }
        switch (z) {
            case false:
                z = createTextView(context2, attributeSet);
                verifyNotNull(z, str);
                break;
            case true:
                z = createImageView(context2, attributeSet);
                verifyNotNull(z, str);
                break;
            case true:
                z = createButton(context2, attributeSet);
                verifyNotNull(z, str);
                break;
            case true:
                z = createEditText(context2, attributeSet);
                verifyNotNull(z, str);
                break;
            case true:
                z = createSpinner(context2, attributeSet);
                verifyNotNull(z, str);
                break;
            case true:
                z = createImageButton(context2, attributeSet);
                verifyNotNull(z, str);
                break;
            case true:
                z = createCheckBox(context2, attributeSet);
                verifyNotNull(z, str);
                break;
            case true:
                z = createRadioButton(context2, attributeSet);
                verifyNotNull(z, str);
                break;
            case true:
                z = createCheckedTextView(context2, attributeSet);
                verifyNotNull(z, str);
                break;
            case true:
                z = createAutoCompleteTextView(context2, attributeSet);
                verifyNotNull(z, str);
                break;
            case true:
                z = createMultiAutoCompleteTextView(context2, attributeSet);
                verifyNotNull(z, str);
                break;
            case true:
                z = createRatingBar(context2, attributeSet);
                verifyNotNull(z, str);
                break;
            case true:
                z = createSeekBar(context2, attributeSet);
                verifyNotNull(z, str);
                break;
            case true:
                z = createToggleButton(context2, attributeSet);
                verifyNotNull(z, str);
                break;
            default:
                z = createView(context2, str, attributeSet);
                break;
        }
        if (!(z || context == context2)) {
            z = createViewFromTag(context2, str, attributeSet);
        }
        if (z) {
            checkOnClickListener(z, attributeSet);
        }
        return z;
    }

    @NonNull
    protected AppCompatTextView createTextView(Context context, AttributeSet attributeSet) {
        return new AppCompatTextView(context, attributeSet);
    }

    @NonNull
    protected AppCompatImageView createImageView(Context context, AttributeSet attributeSet) {
        return new AppCompatImageView(context, attributeSet);
    }

    @NonNull
    protected AppCompatButton createButton(Context context, AttributeSet attributeSet) {
        return new AppCompatButton(context, attributeSet);
    }

    @NonNull
    protected AppCompatEditText createEditText(Context context, AttributeSet attributeSet) {
        return new AppCompatEditText(context, attributeSet);
    }

    @NonNull
    protected AppCompatSpinner createSpinner(Context context, AttributeSet attributeSet) {
        return new AppCompatSpinner(context, attributeSet);
    }

    @NonNull
    protected AppCompatImageButton createImageButton(Context context, AttributeSet attributeSet) {
        return new AppCompatImageButton(context, attributeSet);
    }

    @NonNull
    protected AppCompatCheckBox createCheckBox(Context context, AttributeSet attributeSet) {
        return new AppCompatCheckBox(context, attributeSet);
    }

    @NonNull
    protected AppCompatRadioButton createRadioButton(Context context, AttributeSet attributeSet) {
        return new AppCompatRadioButton(context, attributeSet);
    }

    @NonNull
    protected AppCompatCheckedTextView createCheckedTextView(Context context, AttributeSet attributeSet) {
        return new AppCompatCheckedTextView(context, attributeSet);
    }

    @NonNull
    protected AppCompatAutoCompleteTextView createAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        return new AppCompatAutoCompleteTextView(context, attributeSet);
    }

    @NonNull
    protected AppCompatMultiAutoCompleteTextView createMultiAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        return new AppCompatMultiAutoCompleteTextView(context, attributeSet);
    }

    @NonNull
    protected AppCompatRatingBar createRatingBar(Context context, AttributeSet attributeSet) {
        return new AppCompatRatingBar(context, attributeSet);
    }

    @NonNull
    protected AppCompatSeekBar createSeekBar(Context context, AttributeSet attributeSet) {
        return new AppCompatSeekBar(context, attributeSet);
    }

    @NonNull
    protected AppCompatToggleButton createToggleButton(Context context, AttributeSet attributeSet) {
        return new AppCompatToggleButton(context, attributeSet);
    }

    private void verifyNotNull(View view, String str) {
        if (view == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(getClass().getName());
            stringBuilder.append(" asked to inflate view for <");
            stringBuilder.append(str);
            stringBuilder.append(">, but returned null");
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    private android.view.View createViewFromTag(android.content.Context r5, java.lang.String r6, android.util.AttributeSet r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:37)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:306)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler$1.run(JadxDecompiler.java:199)
*/
        /*
        r4 = this;
        r0 = "view";
        r0 = r6.equals(r0);
        r1 = 0;
        if (r0 == 0) goto L_0x0010;
    L_0x000a:
        r6 = "class";
        r6 = r7.getAttributeValue(r1, r6);
    L_0x0010:
        r0 = 1;
        r2 = 0;
        r3 = r4.mConstructorArgs;	 Catch:{ Exception -> 0x0057, all -> 0x004f }
        r3[r2] = r5;	 Catch:{ Exception -> 0x0057, all -> 0x004f }
        r3 = r4.mConstructorArgs;	 Catch:{ Exception -> 0x0057, all -> 0x004f }
        r3[r0] = r7;	 Catch:{ Exception -> 0x0057, all -> 0x004f }
        r7 = -1;	 Catch:{ Exception -> 0x0057, all -> 0x004f }
        r3 = 46;	 Catch:{ Exception -> 0x0057, all -> 0x004f }
        r3 = r6.indexOf(r3);	 Catch:{ Exception -> 0x0057, all -> 0x004f }
        if (r7 != r3) goto L_0x0044;	 Catch:{ Exception -> 0x0057, all -> 0x004f }
    L_0x0023:
        r7 = 0;	 Catch:{ Exception -> 0x0057, all -> 0x004f }
    L_0x0024:
        r3 = sClassPrefixList;	 Catch:{ Exception -> 0x0057, all -> 0x004f }
        r3 = r3.length;	 Catch:{ Exception -> 0x0057, all -> 0x004f }
        if (r7 >= r3) goto L_0x003d;	 Catch:{ Exception -> 0x0057, all -> 0x004f }
    L_0x0029:
        r3 = sClassPrefixList;	 Catch:{ Exception -> 0x0057, all -> 0x004f }
        r3 = r3[r7];	 Catch:{ Exception -> 0x0057, all -> 0x004f }
        r3 = r4.createViewByPrefix(r5, r6, r3);	 Catch:{ Exception -> 0x0057, all -> 0x004f }
        if (r3 == 0) goto L_0x003a;
    L_0x0033:
        r5 = r4.mConstructorArgs;
        r5[r2] = r1;
        r5[r0] = r1;
        return r3;
    L_0x003a:
        r7 = r7 + 1;
        goto L_0x0024;
    L_0x003d:
        r5 = r4.mConstructorArgs;
        r5[r2] = r1;
        r5[r0] = r1;
        return r1;
    L_0x0044:
        r5 = r4.createViewByPrefix(r5, r6, r1);	 Catch:{ Exception -> 0x0057, all -> 0x004f }
        r6 = r4.mConstructorArgs;
        r6[r2] = r1;
        r6[r0] = r1;
        return r5;
    L_0x004f:
        r5 = move-exception;
        r6 = r4.mConstructorArgs;
        r6[r2] = r1;
        r6[r0] = r1;
        throw r5;
    L_0x0057:
        r5 = r4.mConstructorArgs;
        r5[r2] = r1;
        r5[r0] = r1;
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatViewInflater.createViewFromTag(android.content.Context, java.lang.String, android.util.AttributeSet):android.view.View");
    }

    private void checkOnClickListener(View view, AttributeSet attributeSet) {
        Context context = view.getContext();
        if (!(context instanceof ContextWrapper)) {
            return;
        }
        if (VERSION.SDK_INT < 15 || ViewCompat.hasOnClickListeners(view)) {
            attributeSet = context.obtainStyledAttributes(attributeSet, sOnClickAttrs);
            String string = attributeSet.getString(0);
            if (string != null) {
                view.setOnClickListener(new DeclaredOnClickListener(view, string));
            }
            attributeSet.recycle();
        }
    }

    private android.view.View createViewByPrefix(android.content.Context r2, java.lang.String r3, java.lang.String r4) throws java.lang.ClassNotFoundException, android.view.InflateException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:37)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:306)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler$1.run(JadxDecompiler.java:199)
*/
        /*
        r1 = this;
        r0 = sConstructorMap;
        r0 = r0.get(r3);
        r0 = (java.lang.reflect.Constructor) r0;
        if (r0 != 0) goto L_0x0037;
    L_0x000a:
        if (r4 == 0) goto L_0x001c;
    L_0x000c:
        r0 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0044 }
        r0.<init>();	 Catch:{ Exception -> 0x0044 }
        r0.append(r4);	 Catch:{ Exception -> 0x0044 }
        r0.append(r3);	 Catch:{ Exception -> 0x0044 }
        r4 = r0.toString();	 Catch:{ Exception -> 0x0044 }
        goto L_0x001d;	 Catch:{ Exception -> 0x0044 }
    L_0x001c:
        r4 = r3;	 Catch:{ Exception -> 0x0044 }
    L_0x001d:
        r0 = 0;	 Catch:{ Exception -> 0x0044 }
        r2 = r2.getClassLoader();	 Catch:{ Exception -> 0x0044 }
        r2 = java.lang.Class.forName(r4, r0, r2);	 Catch:{ Exception -> 0x0044 }
        r4 = android.view.View.class;	 Catch:{ Exception -> 0x0044 }
        r2 = r2.asSubclass(r4);	 Catch:{ Exception -> 0x0044 }
        r4 = sConstructorSignature;	 Catch:{ Exception -> 0x0044 }
        r0 = r2.getConstructor(r4);	 Catch:{ Exception -> 0x0044 }
        r2 = sConstructorMap;	 Catch:{ Exception -> 0x0044 }
        r2.put(r3, r0);	 Catch:{ Exception -> 0x0044 }
    L_0x0037:
        r2 = 1;	 Catch:{ Exception -> 0x0044 }
        r0.setAccessible(r2);	 Catch:{ Exception -> 0x0044 }
        r2 = r1.mConstructorArgs;	 Catch:{ Exception -> 0x0044 }
        r2 = r0.newInstance(r2);	 Catch:{ Exception -> 0x0044 }
        r2 = (android.view.View) r2;	 Catch:{ Exception -> 0x0044 }
        return r2;
    L_0x0044:
        r2 = 0;
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatViewInflater.createViewByPrefix(android.content.Context, java.lang.String, java.lang.String):android.view.View");
    }

    private static Context themifyContext(Context context, AttributeSet attributeSet, boolean z, boolean z2) {
        attributeSet = context.obtainStyledAttributes(attributeSet, R.styleable.View, 0, 0);
        int resourceId = z ? attributeSet.getResourceId(R.styleable.View_android_theme, 0) : false;
        if (z2 && !resourceId != false) {
            resourceId = attributeSet.getResourceId(R.styleable.View_theme, 0);
            if (resourceId == true) {
                Log.i(LOG_TAG, "app:theme is now deprecated. Please move to using android:theme instead.");
            }
        }
        attributeSet.recycle();
        if (resourceId == true) {
            return ((context instanceof ContextThemeWrapper) == null || ((ContextThemeWrapper) context).getThemeResId() != resourceId) ? new ContextThemeWrapper(context, resourceId) : context;
        } else {
            return context;
        }
    }
}
