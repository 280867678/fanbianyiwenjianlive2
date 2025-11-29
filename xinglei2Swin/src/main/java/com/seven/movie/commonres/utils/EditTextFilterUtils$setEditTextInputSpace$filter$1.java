package com.seven.movie.commonres.utils;

import android.text.InputFilter;
import android.text.Spanned;
import com.seven.movie.common.utils.IOUtils;
import com.slzhibo.library.utils.ConstantUtils;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J<\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¨\u0006\f"}, d2 = {"com/seven/movie/commonres/utils/EditTextFilterUtils$setEditTextInputSpace$filter$1", "Landroid/text/InputFilter;", "filter", "", "source", "start", "", "end", "dest", "Landroid/text/Spanned;", "dstart", "dend", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class EditTextFilterUtils$setEditTextInputSpace$filter$1 implements InputFilter {
    EditTextFilterUtils$setEditTextInputSpace$filter$1() {
    }

    @NotNull
    public CharSequence filter(@Nullable CharSequence charSequence, int i, int i2, @Nullable Spanned spanned, int i3, int i4) {
        if (charSequence != null) {
            charSequence = charSequence.toString();
            if (charSequence != null) {
                return StringsKt.replace$default(StringsKt.replace$default(charSequence, ConstantUtils.PLACEHOLDER_STR_ONE, "", null, 4, 0), IOUtils.LINE_SEPARATOR_UNIX, "", false, 4, null);
            }
        }
        return "";
    }
}
