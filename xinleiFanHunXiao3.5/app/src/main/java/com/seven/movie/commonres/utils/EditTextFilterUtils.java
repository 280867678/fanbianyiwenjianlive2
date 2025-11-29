package com.seven.movie.commonres.utils;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.EditText;
import com.seven.movie.common.utils.IOUtils;
import com.slzhibo.library.utils.ConstantUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m104d2 = {"Lcom/seven/movie/commonres/utils/EditTextFilterUtils;", "", "()V", "setEditTextInputSpace", "", "editText", "Landroid/widget/EditText;", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class EditTextFilterUtils {
    public static final EditTextFilterUtils INSTANCE = new EditTextFilterUtils();

    private EditTextFilterUtils() {
    }

    public final void setEditTextInputSpace(@NotNull EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        editText.setFilters(new InputFilter[]{new InputFilter() { // from class: com.seven.movie.commonres.utils.EditTextFilterUtils$setEditTextInputSpace$filter$1
            @Override // android.text.InputFilter
            @NotNull
            public CharSequence filter(@Nullable CharSequence charSequence, int i, int i2, @Nullable Spanned spanned, int i3, int i4) {
                String obj;
                return (charSequence == null || (obj = charSequence.toString()) == null) ? "" : StringsKt.replace$default(StringsKt.replace$default(obj, ConstantUtils.PLACEHOLDER_STR_ONE, "", false, 4, (Object) null), IOUtils.LINE_SEPARATOR_UNIX, "", false, 4, (Object) null);
            }
        }});
    }
}
