package com.seven.movie.commonres.utils;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.EditText;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public class FilterUtils {
    public static String getFilterValue(Map<Integer, String> map) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < map.size(); i++) {
            if (i != map.size() - 1) {
                stringBuffer.append(map.get(Integer.valueOf(i)));
                stringBuffer.append(" ･ ");
            } else {
                stringBuffer.append(map.get(Integer.valueOf(i)));
            }
        }
        return stringBuffer.toString();
    }

    public static List<SearchTypep> getSelectClassificationInfo(List<SearchTypep> list) {
        ArrayList arrayList = new ArrayList();
        if (list == null || list.size() == 0) {
            return null;
        }
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).isSelect()) {
                arrayList.add(list.get(i));
            }
        }
        return arrayList;
    }

    public static List<Integer> getTypeIds(List<SearchTypep> list) {
        ArrayList arrayList = new ArrayList();
        if (!(list == null || list.size() == 0)) {
            for (int i = 0; i < list.size(); i++) {
                arrayList.add(Integer.valueOf(list.get(i).getId()));
            }
        }
        return arrayList;
    }

    public static InputFilter getInputFilter() {
        return new InputFilter() { // from class: com.seven.movie.commonres.utils.FilterUtils.1
            Pattern pattern = Pattern.compile("[^a-zA-Z0-9\\u4E00-\\u9FA5]");

            @Override // android.text.InputFilter
            public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                if (!this.pattern.matcher(charSequence).find()) {
                    return null;
                }
                return "";
            }
        };
    }

    public static void setFilterEditText(InputFilter inputFilter, int i, EditText editText) {
        editText.setFilters(new InputFilter[]{inputFilter, new InputFilter.LengthFilter(i)});
    }

    public static void setFilterChineseCharacter(int i, EditText editText) {
        setFilterEditText(getInputFilter(), i, editText);
    }
}
