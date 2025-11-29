package co.tinode.tinodesdk.model;

import com.fasterxml.jackson.annotation.AbstractC4752n;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public class MsgServerCtrl {
    public int code;

    /* renamed from: id */
    public String f3984id;
    public Map<String, Object> params;
    public String text;
    public String topic;

    /* renamed from: ts */
    public Date f3985ts;

    @AbstractC4752n
    public Integer getIntParam(String str) {
        Map<String, Object> map = this.params;
        if (map != null) {
            return (Integer) map.get(str);
        }
        return null;
    }

    @AbstractC4752n
    public String getStringParam(String str) {
        Map<String, Object> map = this.params;
        if (map != null) {
            return (String) map.get(str);
        }
        return null;
    }

    @AbstractC4752n
    public Iterator<String> getStringIteratorParam(String str) {
        Map<String, Object> map = this.params;
        Iterable iterable = map != null ? (Iterable) map.get(str) : null;
        if (iterable == null || !iterable.iterator().hasNext()) {
            return null;
        }
        return iterable.iterator();
    }
}
