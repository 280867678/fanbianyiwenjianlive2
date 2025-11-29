package com.seven.movie.common.utils;

import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import com.seven.movie.common.mvp.model.entity.DeleteBean;
import com.seven.movie.commonres.widget.HEditText;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.List;
import org.slf4j.Marker;

/* loaded from: classes10.dex */
public class EditUitls {
    public static <T extends DeleteBean> List<T> setSelectedData(List<T> list) {
        for (int i = 0; i < list.size(); i++) {
            list.get(i).setSelect(true);
        }
        return list;
    }

    public static String phoneNumber(String str, String str2) {
        if (str == null || str2 == null) {
            return "";
        }
        int length = str.length();
        if (str2.equals("+86") || str2.equals("86") || str2.equals("")) {
            str = str.replaceAll("^(\\d{3})\\d{4}(\\d+)", "$1****$2");
        } else if (length > 4) {
            str = str.replaceAll("^(\\d{2})\\d+(\\d{2})", "$1****$2");
        }
        if (str2.equals("")) {
            return str;
        }
        if (str2.indexOf(Marker.ANY_NON_NULL_MARKER) < 0) {
            return Marker.ANY_NON_NULL_MARKER + str2 + ConstantUtils.PLACEHOLDER_STR_ONE + str;
        }
        return str2 + ConstantUtils.PLACEHOLDER_STR_ONE + str;
    }

    public static boolean isShouldHideKeyboard(View view, MotionEvent motionEvent) {
        if (view == null || !(view instanceof EditText)) {
            return false;
        }
        if ((view instanceof HEditText) && ((HEditText) view).isShowKeyboard()) {
            return false;
        }
        int[] iArr = {0, 0};
        view.getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        return motionEvent.getX() <= ((float) i) || motionEvent.getX() >= ((float) (view.getWidth() + i)) || motionEvent.getY() <= ((float) i2) || motionEvent.getY() >= ((float) (view.getHeight() + i2));
    }
}
