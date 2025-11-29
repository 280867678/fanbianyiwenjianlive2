package com.seven.movie.commonres.utils;

import android.text.InputFilter;
import android.widget.EditText;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/seven/movie/commonres/utils/EditTextFilterUtils;", "", "()V", "setEditTextInputSpace", "", "editText", "Landroid/widget/EditText;", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class EditTextFilterUtils {
    public static final EditTextFilterUtils INSTANCE = new EditTextFilterUtils();

    private EditTextFilterUtils() {
    }

    public final void setEditTextInputSpace(@NotNull EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        editText.setFilters(new InputFilter[]{new EditTextFilterUtils$setEditTextInputSpace$filter$1()});
    }
}
