package com.gen.mh.webapp_extensions.plugins;

import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import com.gen.mh.webapp_extensions.matisse.Matisse;
import com.gen.mh.webapp_extensions.matisse.MimeType;
import com.gen.mh.webapp_extensions.matisse.listener.OnCheckedListener;
import com.gen.mh.webapp_extensions.matisse.listener.OnSelectedListener;
import com.gen.mh.webapps.utils.Logger;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class PickImagePlugin$2$1 implements Observer<Boolean> {
    final /* synthetic */ PickImagePlugin$2 this$1;

    public void onComplete() {
    }

    public void onError(Throwable th) {
    }

    public void onSubscribe(Disposable disposable) {
    }

    PickImagePlugin$2$1(PickImagePlugin$2 pickImagePlugin$2) {
        this.this$1 = pickImagePlugin$2;
    }

    public void onNext(Boolean bool) {
        if (bool.booleanValue() != null) {
            Matisse.from(this.this$1.this$0.getWebViewFragment().getFragment()).choose(MimeType.ofImage(), false).countable(true).capture(this.this$1.val$cameraEnable).spanCount(4).maxSelectable(this.this$1.val$count).restrictOrientation(1).thumbnailScale(0.85f).setOnSelectedListener(new OnSelectedListener() {
                public void onSelected(@NonNull List<Uri> list, @NonNull List<String> list2) {
                    list = new StringBuilder();
                    list.append("onSelected: pathList=");
                    list.append(list2);
                    Log.e("onSelected", list.toString());
                }
            }).originalEnable(false).showSingleMediaType(true).maxOriginalSize(10).autoHideToolbarOnSingleTap(true).setOnCheckedListener(new OnCheckedListener() {
                public void onCheck(boolean z) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("onCheck: isChecked=");
                    stringBuilder.append(z);
                    Log.e("isChecked", stringBuilder.toString());
                }
            }).forResult(13158, this.this$1.this$0.getWebViewFragment().getTempDir().getAbsolutePath());
            return;
        }
        bool = "permission is not allowed";
        Logger.i(bool);
        Map hashMap = new HashMap();
        hashMap.put("success", Boolean.valueOf(false));
        hashMap.put("msg", bool);
        this.this$1.this$0.pluginCallback.response(hashMap);
    }
}
