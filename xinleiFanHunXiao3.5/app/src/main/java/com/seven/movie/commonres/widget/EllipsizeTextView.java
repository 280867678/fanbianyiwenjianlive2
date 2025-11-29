package com.seven.movie.commonres.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.seven.movie.common.utils.IOUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\f\u001a\u00020\bJ\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\u000e\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m104d2 = {"Lcom/seven/movie/commonres/widget/EllipsizeTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "enableEllipsizeWorkaround", "", "isMaxLines", "spannableStringBuilder", "Landroid/text/SpannableStringBuilder;", "isMaxlines", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "setEnableEllipsizeWorkaround", "Companion", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class EllipsizeTextView extends AppCompatTextView {
    public static final Companion Companion = new Companion(null);
    private static final String THREE_DOTS = "...";
    private static final int THREE_DOTS_LENGTH = 3;
    private HashMap _$_findViewCache;
    private volatile boolean enableEllipsizeWorkaround;
    private boolean isMaxLines;
    private SpannableStringBuilder spannableStringBuilder;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EllipsizeTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.enableEllipsizeWorkaround = true;
    }

    public /* synthetic */ EllipsizeTextView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public final void setEnableEllipsizeWorkaround(boolean z) {
        this.enableEllipsizeWorkaround = z;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(@Nullable Canvas canvas) {
        boolean contains$default;
        SpannableStringBuilder append;
        boolean contains$default2;
        SpannableStringBuilder append2;
        if (this.enableEllipsizeWorkaround && Build.VERSION.SDK_INT >= 16) {
            Layout layout = getLayout();
            Intrinsics.checkNotNullExpressionValue(layout, "getLayout()");
            this.isMaxLines = layout.getLineCount() > getMaxLines();
            if (layout.getLineCount() >= getMaxLines()) {
                CharSequence text = getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText()");
                int lineVisibleEnd = layout.getLineVisibleEnd(getMaxLines() - 1);
                if (lineVisibleEnd >= 3 && text.length() > lineVisibleEnd) {
                    SpannableStringBuilder spannableStringBuilder = this.spannableStringBuilder;
                    if (spannableStringBuilder == null) {
                        this.spannableStringBuilder = new SpannableStringBuilder();
                    } else if (spannableStringBuilder != null) {
                        spannableStringBuilder.clear();
                    }
                    if (text instanceof String) {
                        String substring = ((String) text).substring(0, lineVisibleEnd);
                        Intrinsics.checkNotNullExpressionValue(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        contains$default2 = StringsKt__StringsKt.contains$default((CharSequence) substring, (CharSequence) IOUtils.LINE_SEPARATOR_UNIX, false, 2, (Object) null);
                        if (contains$default2) {
                            SpannableStringBuilder spannableStringBuilder2 = this.spannableStringBuilder;
                            if (spannableStringBuilder2 != null) {
                                spannableStringBuilder2.append(text.subSequence(0, lineVisibleEnd));
                            }
                        } else {
                            SpannableStringBuilder spannableStringBuilder3 = this.spannableStringBuilder;
                            if (!(spannableStringBuilder3 == null || (append2 = spannableStringBuilder3.append(text.subSequence(0, lineVisibleEnd - 3))) == null)) {
                                append2.append((CharSequence) THREE_DOTS);
                            }
                        }
                    } else {
                        String obj = text.toString();
                        if (obj != null) {
                            String substring2 = obj.substring(0, lineVisibleEnd);
                            Intrinsics.checkNotNullExpressionValue(substring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                            contains$default = StringsKt__StringsKt.contains$default((CharSequence) substring2, (CharSequence) IOUtils.LINE_SEPARATOR_UNIX, false, 2, (Object) null);
                            if (contains$default) {
                                SpannableStringBuilder spannableStringBuilder4 = this.spannableStringBuilder;
                                if (spannableStringBuilder4 != null) {
                                    spannableStringBuilder4.append(text.subSequence(0, lineVisibleEnd));
                                }
                            } else {
                                SpannableStringBuilder spannableStringBuilder5 = this.spannableStringBuilder;
                                if (!(spannableStringBuilder5 == null || (append = spannableStringBuilder5.append(text.subSequence(0, lineVisibleEnd - 3))) == null)) {
                                    append.append((CharSequence) THREE_DOTS);
                                }
                            }
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                    }
                    setText(this.spannableStringBuilder);
                }
            }
        }
        super.onDraw(canvas);
    }

    public final boolean isMaxlines() {
        return this.isMaxLines;
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m104d2 = {"Lcom/seven/movie/commonres/widget/EllipsizeTextView$Companion;", "", "()V", "THREE_DOTS", "", "THREE_DOTS_LENGTH", "", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes10.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
