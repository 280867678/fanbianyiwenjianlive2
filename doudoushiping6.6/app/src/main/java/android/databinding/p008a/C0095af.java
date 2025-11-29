package android.databinding.p008a;

import android.databinding.AbstractC0170d;
import android.databinding.AbstractC0173g;
import android.databinding.AbstractC0174h;
import android.databinding.AbstractC0179l;
import android.databinding.AbstractC0180m;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.annotation.RestrictTo;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.text.method.DialerKeyListener;
import android.text.method.DigitsKeyListener;
import android.text.method.KeyListener;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TextKeyListener;
import android.util.Log;
import android.widget.TextView;
import com.android.databinding.library.baseAdapters.C3090R;

@AbstractC0174h(m72308a = {@AbstractC0173g(m72311a = TextView.class, m72310b = "android:autoLink", m72309c = "setAutoLinkMask"), @AbstractC0173g(m72311a = TextView.class, m72310b = "android:drawablePadding", m72309c = "setCompoundDrawablePadding"), @AbstractC0173g(m72311a = TextView.class, m72310b = "android:editorExtras", m72309c = "setInputExtras"), @AbstractC0173g(m72311a = TextView.class, m72310b = "android:inputType", m72309c = "setRawInputType"), @AbstractC0173g(m72311a = TextView.class, m72310b = "android:scrollHorizontally", m72309c = "setHorizontallyScrolling"), @AbstractC0173g(m72311a = TextView.class, m72310b = "android:textAllCaps", m72309c = "setAllCaps"), @AbstractC0173g(m72311a = TextView.class, m72310b = "android:textColorHighlight", m72309c = "setHighlightColor"), @AbstractC0173g(m72311a = TextView.class, m72310b = "android:textColorHint", m72309c = "setHintTextColor"), @AbstractC0173g(m72311a = TextView.class, m72310b = "android:textColorLink", m72309c = "setLinkTextColor"), @AbstractC0173g(m72311a = TextView.class, m72310b = "android:onEditorAction", m72309c = "setOnEditorActionListener")})
@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
/* renamed from: android.databinding.a.af */
/* loaded from: classes3.dex */
public class C0095af {

    /* renamed from: a */
    public static final int f138a = 1;

    /* renamed from: b */
    public static final int f139b = 3;

    /* renamed from: c */
    public static final int f140c = 5;

    /* renamed from: d */
    private static final String f141d = "TextViewBindingAdapters";

    /* renamed from: android.databinding.a.af$a */
    /* loaded from: classes3.dex */
    public interface AbstractC0097a {
        /* renamed from: a */
        void m72400a(Editable editable);
    }

    /* renamed from: android.databinding.a.af$b */
    /* loaded from: classes3.dex */
    public interface AbstractC0098b {
        /* renamed from: a */
        void m72399a(CharSequence charSequence, int i, int i2, int i3);
    }

    /* renamed from: android.databinding.a.af$c */
    /* loaded from: classes3.dex */
    public interface AbstractC0099c {
        /* renamed from: a */
        void m72398a(CharSequence charSequence, int i, int i2, int i3);
    }

    @AbstractC0170d(m72314a = {"android:text"})
    /* renamed from: a */
    public static void m72421a(TextView textView, CharSequence charSequence) {
        CharSequence text = textView.getText();
        if (charSequence == text) {
            return;
        }
        if (charSequence != null || text.length() != 0) {
            if (charSequence instanceof Spanned) {
                if (charSequence.equals(text)) {
                    return;
                }
            } else if (!m72419a(charSequence, text)) {
                return;
            }
            textView.setText(charSequence);
        }
    }

    @AbstractC0179l(m72279a = "android:text", m72278b = "android:textAttrChanged")
    /* renamed from: a */
    public static String m72428a(TextView textView) {
        return textView.getText().toString();
    }

    @AbstractC0170d(m72314a = {"android:autoText"})
    /* renamed from: a */
    public static void m72420a(TextView textView, boolean z) {
        KeyListener keyListener = textView.getKeyListener();
        TextKeyListener.Capitalize capitalize = TextKeyListener.Capitalize.NONE;
        int inputType = keyListener != null ? keyListener.getInputType() : 0;
        if ((inputType & 4096) != 0) {
            capitalize = TextKeyListener.Capitalize.CHARACTERS;
        } else if ((inputType & 8192) != 0) {
            capitalize = TextKeyListener.Capitalize.WORDS;
        } else if ((inputType & 16384) != 0) {
            capitalize = TextKeyListener.Capitalize.SENTENCES;
        }
        textView.setKeyListener(TextKeyListener.getInstance(z, capitalize));
    }

    @AbstractC0170d(m72314a = {"android:capitalize"})
    /* renamed from: a */
    public static void m72423a(TextView textView, TextKeyListener.Capitalize capitalize) {
        textView.setKeyListener(TextKeyListener.getInstance((textView.getKeyListener().getInputType() & 32768) != 0, capitalize));
    }

    @AbstractC0170d(m72314a = {"android:bufferType"})
    /* renamed from: a */
    public static void m72422a(TextView textView, TextView.BufferType bufferType) {
        textView.setText(textView.getText(), bufferType);
    }

    @AbstractC0170d(m72314a = {"android:digits"})
    /* renamed from: b */
    public static void m72415b(TextView textView, CharSequence charSequence) {
        if (charSequence != null) {
            textView.setKeyListener(DigitsKeyListener.getInstance(charSequence.toString()));
        } else if (textView.getKeyListener() instanceof DigitsKeyListener) {
            textView.setKeyListener(null);
        }
    }

    @AbstractC0170d(m72314a = {"android:numeric"})
    /* renamed from: a */
    public static void m72426a(TextView textView, int i) {
        boolean z = true;
        boolean z2 = (i & 3) != 0;
        if ((i & 5) == 0) {
            z = false;
        }
        textView.setKeyListener(DigitsKeyListener.getInstance(z2, z));
    }

    @AbstractC0170d(m72314a = {"android:phoneNumber"})
    /* renamed from: b */
    public static void m72414b(TextView textView, boolean z) {
        if (z) {
            textView.setKeyListener(DialerKeyListener.getInstance());
        } else if (textView.getKeyListener() instanceof DialerKeyListener) {
            textView.setKeyListener(null);
        }
    }

    /* renamed from: a */
    private static void m72429a(Drawable drawable) {
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        }
    }

    @AbstractC0170d(m72314a = {"android:drawableBottom"})
    /* renamed from: a */
    public static void m72424a(TextView textView, Drawable drawable) {
        m72429a(drawable);
        Drawable[] compoundDrawables = textView.getCompoundDrawables();
        textView.setCompoundDrawables(compoundDrawables[0], compoundDrawables[1], compoundDrawables[2], drawable);
    }

    @AbstractC0170d(m72314a = {"android:drawableLeft"})
    /* renamed from: b */
    public static void m72416b(TextView textView, Drawable drawable) {
        m72429a(drawable);
        Drawable[] compoundDrawables = textView.getCompoundDrawables();
        textView.setCompoundDrawables(drawable, compoundDrawables[1], compoundDrawables[2], compoundDrawables[3]);
    }

    @AbstractC0170d(m72314a = {"android:drawableRight"})
    /* renamed from: c */
    public static void m72411c(TextView textView, Drawable drawable) {
        m72429a(drawable);
        Drawable[] compoundDrawables = textView.getCompoundDrawables();
        textView.setCompoundDrawables(compoundDrawables[0], compoundDrawables[1], drawable, compoundDrawables[3]);
    }

    @AbstractC0170d(m72314a = {"android:drawableTop"})
    /* renamed from: d */
    public static void m72406d(TextView textView, Drawable drawable) {
        m72429a(drawable);
        Drawable[] compoundDrawables = textView.getCompoundDrawables();
        textView.setCompoundDrawables(compoundDrawables[0], drawable, compoundDrawables[2], compoundDrawables[3]);
    }

    @AbstractC0170d(m72314a = {"android:drawableStart"})
    /* renamed from: e */
    public static void m72403e(TextView textView, Drawable drawable) {
        if (Build.VERSION.SDK_INT < 17) {
            m72416b(textView, drawable);
            return;
        }
        m72429a(drawable);
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        textView.setCompoundDrawablesRelative(drawable, compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
    }

    @AbstractC0170d(m72314a = {"android:drawableEnd"})
    /* renamed from: f */
    public static void m72401f(TextView textView, Drawable drawable) {
        if (Build.VERSION.SDK_INT < 17) {
            m72411c(textView, drawable);
            return;
        }
        m72429a(drawable);
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        textView.setCompoundDrawablesRelative(compoundDrawablesRelative[0], compoundDrawablesRelative[1], drawable, compoundDrawablesRelative[3]);
    }

    @AbstractC0170d(m72314a = {"android:imeActionLabel"})
    /* renamed from: c */
    public static void m72410c(TextView textView, CharSequence charSequence) {
        textView.setImeActionLabel(charSequence, textView.getImeActionId());
    }

    @AbstractC0170d(m72314a = {"android:imeActionId"})
    /* renamed from: b */
    public static void m72417b(TextView textView, int i) {
        textView.setImeActionLabel(textView.getImeActionLabel(), i);
    }

    @AbstractC0170d(m72314a = {"android:inputMethod"})
    /* renamed from: d */
    public static void m72405d(TextView textView, CharSequence charSequence) {
        try {
            textView.setKeyListener((KeyListener) Class.forName(charSequence.toString()).newInstance());
        } catch (ClassNotFoundException e) {
            Log.e(f141d, "Could not create input method: " + ((Object) charSequence), e);
        } catch (IllegalAccessException e2) {
            Log.e(f141d, "Could not create input method: " + ((Object) charSequence), e2);
        } catch (InstantiationException e3) {
            Log.e(f141d, "Could not create input method: " + ((Object) charSequence), e3);
        }
    }

    @AbstractC0170d(m72314a = {"android:lineSpacingExtra"})
    /* renamed from: a */
    public static void m72427a(TextView textView, float f) {
        if (Build.VERSION.SDK_INT >= 16) {
            textView.setLineSpacing(f, textView.getLineSpacingMultiplier());
        } else {
            textView.setLineSpacing(f, 1.0f);
        }
    }

    @AbstractC0170d(m72314a = {"android:lineSpacingMultiplier"})
    /* renamed from: b */
    public static void m72418b(TextView textView, float f) {
        if (Build.VERSION.SDK_INT >= 16) {
            textView.setLineSpacing(textView.getLineSpacingExtra(), f);
        } else {
            textView.setLineSpacing(0.0f, f);
        }
    }

    @AbstractC0170d(m72314a = {"android:maxLength"})
    /* renamed from: c */
    public static void m72412c(TextView textView, int i) {
        boolean z;
        InputFilter[] filters = textView.getFilters();
        if (filters == null) {
            filters = new InputFilter[]{new InputFilter.LengthFilter(i)};
        } else {
            int i2 = 0;
            while (true) {
                if (i2 >= filters.length) {
                    z = false;
                    break;
                }
                InputFilter inputFilter = filters[i2];
                if (inputFilter instanceof InputFilter.LengthFilter) {
                    if (Build.VERSION.SDK_INT < 21 || ((InputFilter.LengthFilter) inputFilter).getMax() != i) {
                        filters[i2] = new InputFilter.LengthFilter(i);
                    }
                    z = true;
                } else {
                    i2++;
                }
            }
            if (!z) {
                InputFilter[] inputFilterArr = new InputFilter[filters.length + 1];
                System.arraycopy(filters, 0, inputFilterArr, 0, filters.length);
                inputFilterArr[inputFilterArr.length - 1] = new InputFilter.LengthFilter(i);
                filters = inputFilterArr;
            }
        }
        textView.setFilters(filters);
    }

    @AbstractC0170d(m72314a = {"android:password"})
    /* renamed from: c */
    public static void m72409c(TextView textView, boolean z) {
        if (z) {
            textView.setTransformationMethod(PasswordTransformationMethod.getInstance());
        } else if (textView.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textView.setTransformationMethod(null);
        }
    }

    @AbstractC0170d(m72314a = {"android:shadowColor"})
    /* renamed from: d */
    public static void m72407d(TextView textView, int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            textView.setShadowLayer(textView.getShadowRadius(), textView.getShadowDx(), textView.getShadowDy(), i);
        }
    }

    @AbstractC0170d(m72314a = {"android:shadowDx"})
    /* renamed from: c */
    public static void m72413c(TextView textView, float f) {
        if (Build.VERSION.SDK_INT >= 16) {
            int shadowColor = textView.getShadowColor();
            textView.setShadowLayer(textView.getShadowRadius(), f, textView.getShadowDy(), shadowColor);
        }
    }

    @AbstractC0170d(m72314a = {"android:shadowDy"})
    /* renamed from: d */
    public static void m72408d(TextView textView, float f) {
        if (Build.VERSION.SDK_INT >= 16) {
            int shadowColor = textView.getShadowColor();
            textView.setShadowLayer(textView.getShadowRadius(), textView.getShadowDx(), f, shadowColor);
        }
    }

    @AbstractC0170d(m72314a = {"android:shadowRadius"})
    /* renamed from: e */
    public static void m72404e(TextView textView, float f) {
        if (Build.VERSION.SDK_INT >= 16) {
            textView.setShadowLayer(f, textView.getShadowDx(), textView.getShadowDy(), textView.getShadowColor());
        }
    }

    @AbstractC0170d(m72314a = {"android:textSize"})
    /* renamed from: f */
    public static void m72402f(TextView textView, float f) {
        textView.setTextSize(0, f);
    }

    /* renamed from: a */
    private static boolean m72419a(CharSequence charSequence, CharSequence charSequence2) {
        if ((charSequence == null) != (charSequence2 == null)) {
            return true;
        }
        if (charSequence == null) {
            return false;
        }
        int length = charSequence.length();
        if (length != charSequence2.length()) {
            return true;
        }
        for (int i = 0; i < length; i++) {
            if (charSequence.charAt(i) != charSequence2.charAt(i)) {
                return true;
            }
        }
        return false;
    }

    @AbstractC0170d(m72314a = {"android:beforeTextChanged", "android:onTextChanged", "android:afterTextChanged", "android:textAttrChanged"}, m72313b = false)
    /* renamed from: a */
    public static void m72425a(TextView textView, final AbstractC0098b bVar, final AbstractC0099c cVar, final AbstractC0097a aVar, final AbstractC0180m mVar) {
        TextWatcher textWatcher = (bVar == null && aVar == null && cVar == null && mVar == null) ? null : new TextWatcher() { // from class: android.databinding.a.af.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                AbstractC0098b bVar2 = AbstractC0098b.this;
                if (bVar2 != null) {
                    bVar2.m72399a(charSequence, i, i2, i3);
                }
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                AbstractC0099c cVar2 = cVar;
                if (cVar2 != null) {
                    cVar2.m72398a(charSequence, i, i2, i3);
                }
                AbstractC0180m mVar2 = mVar;
                if (mVar2 != null) {
                    mVar2.m72277a();
                }
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                AbstractC0097a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.m72400a(editable);
                }
            }
        };
        TextWatcher textWatcher2 = (TextWatcher) C0144r.m72335a(textView, textWatcher, C3090R.C3092id.textWatcher);
        if (textWatcher2 != null) {
            textView.removeTextChangedListener(textWatcher2);
        }
        if (textWatcher != null) {
            textView.addTextChangedListener(textWatcher);
        }
    }
}
