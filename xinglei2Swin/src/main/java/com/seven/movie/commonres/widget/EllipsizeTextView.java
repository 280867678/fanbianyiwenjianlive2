package com.seven.movie.commonres.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build.VERSION;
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
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\f\u001a\u00020\bJ\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\u000e\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/seven/movie/commonres/widget/EllipsizeTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "enableEllipsizeWorkaround", "", "isMaxLines", "spannableStringBuilder", "Landroid/text/SpannableStringBuilder;", "isMaxlines", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "setEnableEllipsizeWorkaround", "Companion", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class EllipsizeTextView extends AppCompatTextView {
    public static final Companion Companion = new Companion();
    private static final String THREE_DOTS = "...";
    private static final int THREE_DOTS_LENGTH = 3;
    private HashMap _$_findViewCache;
    private volatile boolean enableEllipsizeWorkaround;
    private boolean isMaxLines;
    private SpannableStringBuilder spannableStringBuilder;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/seven/movie/commonres/widget/EllipsizeTextView$Companion;", "", "()V", "THREE_DOTS", "", "THREE_DOTS_LENGTH", "", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }
    }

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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public EllipsizeTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet);
        this.enableEllipsizeWorkaround = true;
    }

    public /* synthetic */ EllipsizeTextView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public final void setEnableEllipsizeWorkaround(boolean z) {
        this.enableEllipsizeWorkaround = z;
    }

    protected void onDraw(@Nullable Canvas canvas) {
        if (this.enableEllipsizeWorkaround && VERSION.SDK_INT >= 16) {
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
                    boolean z = text instanceof String;
                    CharSequence charSequence = THREE_DOTS;
                    CharSequence charSequence2 = IOUtils.LINE_SEPARATOR_UNIX;
                    String str = "(this as java.lang.Strin…ing(startIndex, endIndex)";
                    CharSequence substring;
                    SpannableStringBuilder spannableStringBuilder2;
                    SpannableStringBuilder append;
                    if (z) {
                        substring = ((String) text).substring(0, lineVisibleEnd);
                        Intrinsics.checkNotNullExpressionValue(substring, str);
                        if (StringsKt.contains$default(substring, charSequence2, false, 2, null)) {
                            spannableStringBuilder2 = this.spannableStringBuilder;
                            if (spannableStringBuilder2 != null) {
                                spannableStringBuilder2.append(text.subSequence(0, lineVisibleEnd));
                            }
                        } else {
                            spannableStringBuilder = this.spannableStringBuilder;
                            if (spannableStringBuilder != null) {
                                append = spannableStringBuilder.append(text.subSequence(0, lineVisibleEnd - 3));
                                if (append != null) {
                                    append.append(charSequence);
                                }
                            }
                        }
                    } else {
                        String obj = text.toString();
                        if (obj != null) {
                            substring = obj.substring(0, lineVisibleEnd);
                            Intrinsics.checkNotNullExpressionValue(substring, str);
                            if (StringsKt.contains$default(substring, charSequence2, false, 2, null)) {
                                spannableStringBuilder2 = this.spannableStringBuilder;
                                if (spannableStringBuilder2 != null) {
                                    spannableStringBuilder2.append(text.subSequence(0, lineVisibleEnd));
                                }
                            } else {
                                spannableStringBuilder = this.spannableStringBuilder;
                                if (spannableStringBuilder != null) {
                                    append = spannableStringBuilder.append(text.subSequence(0, lineVisibleEnd - 3));
                                    if (append != null) {
                                        append.append(charSequence);
                                    }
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
}
