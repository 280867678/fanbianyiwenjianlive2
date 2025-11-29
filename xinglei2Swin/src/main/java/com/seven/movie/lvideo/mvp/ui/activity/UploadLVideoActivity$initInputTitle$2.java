package com.seven.movie.lvideo.mvp.ui.activity;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.mvp.presenter.UploadLVideoPresenter;
import com.seven.movie.lvideo.mvp.ui.widget.UploadTimeView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"com/seven/movie/lvideo/mvp/ui/activity/UploadLVideoActivity$initInputTitle$2", "Landroid/text/TextWatcher;", "afterTextChanged", "", "s", "Landroid/text/Editable;", "beforeTextChanged", "", "start", "", "count", "after", "onTextChanged", "before", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class UploadLVideoActivity$initInputTitle$2 implements TextWatcher {
    final /* synthetic */ UploadLVideoActivity this$0;

    public void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
    }

    public void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
    }

    UploadLVideoActivity$initInputTitle$2(UploadLVideoActivity uploadLVideoActivity) {
        this.this$0 = uploadLVideoActivity;
    }

    public void afterTextChanged(@Nullable Editable editable) {
        CharSequence charSequence = "0";
        if (UploadLVideoActivity.access$isSet$p(this.this$0) || (Intrinsics.areEqual(String.valueOf(editable), charSequence) ^ 1) == 0) {
            Object obj;
            CharSequence valueOf;
            Object obj2;
            UploadLVideoPresenter access$getMPresenter$p = UploadLVideoActivity.access$getMPresenter$p(this.this$0);
            Integer valueOf2 = access$getMPresenter$p != null ? Integer.valueOf(access$getMPresenter$p.getPrice()) : null;
            Intrinsics.checkNotNull(valueOf2);
            int intValue = valueOf2.intValue() / 100;
            CharSequence valueOf3 = String.valueOf(editable);
            if (valueOf3 != null) {
                if (valueOf3.length() != 0) {
                    obj = null;
                    if (obj == null || Long.parseLong(String.valueOf(editable)) <= ((long) intValue) || intValue == 0) {
                        valueOf = String.valueOf(editable);
                        if (valueOf != null) {
                            if (valueOf.length() == 0) {
                                obj2 = null;
                                if (obj2 == null || (Intrinsics.areEqual(String.valueOf(editable), charSequence) ^ 1) == null) {
                                    ((UploadTimeView) this.this$0._$_findCachedViewById(R.id.uploadTime)).setEnable(false);
                                    return;
                                } else {
                                    ((UploadTimeView) this.this$0._$_findCachedViewById(R.id.uploadTime)).setEnable(true);
                                    return;
                                }
                            }
                        }
                        obj2 = 1;
                        if (obj2 == null) {
                        }
                        ((UploadTimeView) this.this$0._$_findCachedViewById(R.id.uploadTime)).setEnable(false);
                        return;
                    }
                    ((EditText) this.this$0._$_findCachedViewById(R.id.etPrice)).setText(String.valueOf(intValue));
                    EditText editText = (EditText) this.this$0._$_findCachedViewById(R.id.etPrice);
                    EditText editText2 = (EditText) this.this$0._$_findCachedViewById(R.id.etPrice);
                    Intrinsics.checkNotNullExpressionValue(editText2, "etPrice");
                    editText.setSelection(editText2.getText().length());
                    ((UploadTimeView) this.this$0._$_findCachedViewById(R.id.uploadTime)).setEnable(true);
                    return;
                }
            }
            obj = 1;
            if (obj == null) {
            }
            valueOf = String.valueOf(editable);
            if (valueOf != null) {
                if (valueOf.length() == 0) {
                    obj2 = null;
                    if (obj2 == null) {
                    }
                    ((UploadTimeView) this.this$0._$_findCachedViewById(R.id.uploadTime)).setEnable(false);
                    return;
                }
            }
            obj2 = 1;
            if (obj2 == null) {
            }
            ((UploadTimeView) this.this$0._$_findCachedViewById(R.id.uploadTime)).setEnable(false);
            return;
        }
        ((EditText) this.this$0._$_findCachedViewById(R.id.etPrice)).setText(charSequence);
        ((UploadTimeView) this.this$0._$_findCachedViewById(R.id.uploadTime)).setEnable(false);
    }
}
