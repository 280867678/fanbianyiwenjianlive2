package com.seven.movie.commonres.utils;

import android.text.InputFilter;
import android.text.InputFilter.LengthFilter;
import android.text.Spanned;
import android.widget.EditText;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

public class FilterUtils {
    public static String getFilterValue(Map<Integer, String> map) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < map.size(); i++) {
            if (i != map.size() - 1) {
                stringBuffer.append((String) map.get(Integer.valueOf(i)));
                stringBuffer.append(" ･ ");
            } else {
                stringBuffer.append((String) map.get(Integer.valueOf(i)));
            }
        }
        return stringBuffer.toString();
    }

    public static List<SearchTypep> getSelectClassificationInfo(List<SearchTypep> list) {
        List<SearchTypep> arrayList = new ArrayList();
        if (list != null) {
            if (list.size() != 0) {
                for (int i = 0; i < list.size(); i++) {
                    if (((SearchTypep) list.get(i)).isSelect()) {
                        arrayList.add(list.get(i));
                    }
                }
                return arrayList;
            }
        }
        return null;
    }

    public static List<Integer> getTypeIds(List<SearchTypep> list) {
        List<Integer> arrayList = new ArrayList();
        if (list != null) {
            if (list.size() != 0) {
                for (int i = 0; i < list.size(); i++) {
                    arrayList.add(Integer.valueOf(((SearchTypep) list.get(i)).getId()));
                }
            }
        }
        return arrayList;
    }

    public static InputFilter getInputFilter() {
        return new InputFilter() {
            Pattern pattern = Pattern.compile("[^a-zA-Z0-9\\u4E00-\\u9FA5]");

            public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                return this.pattern.matcher(charSequence).find() == null ? null : "";
            }
        };
    }

    public static void setFilterEditText(InputFilter inputFilter, int i, EditText editText) {
        editText.setFilters(new InputFilter[]{inputFilter, new LengthFilter(i)});
    }

    public static void setFilterChineseCharacter(int i, EditText editText) {
        setFilterEditText(getInputFilter(), i, editText);
    }
}
