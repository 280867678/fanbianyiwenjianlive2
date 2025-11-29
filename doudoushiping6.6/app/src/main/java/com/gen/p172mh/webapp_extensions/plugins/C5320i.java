package com.gen.p172mh.webapp_extensions.plugins;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.DialogInterface;
import android.widget.DatePicker;
import android.widget.TimePicker;
import android.widget.Toast;
import com.gen.p172mh.webapp_extensions.views.p178a.AbstractC5522c;
import com.gen.p172mh.webapp_extensions.views.p178a.DialogC5519b;
import com.gen.p172mh.webapps.Plugin;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.google.gson.Gson;
import com.one.cucumber.p292ui.main.ChannelActivity;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.umeng.socialize.net.dplus.C16398a;
import com.xiaomi.mipush.sdk.C16737c;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.gen.mh.webapp_extensions.plugins.i */
/* loaded from: classes4.dex */
public class C5320i extends Plugin {

    /* renamed from: a */
    DialogC5519b f15708a;

    public C5320i() {
        super("picker");
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void process(String str, Plugin.AbstractC5681b bVar) {
        Map map = (Map) new Gson().fromJson(str, (Class<Object>) Map.class);
        if (map != null) {
            String valueOf = String.valueOf(map.get("mode"));
            char c = 65535;
            int hashCode = valueOf.hashCode();
            if (hashCode != 3076014) {
                if (hashCode != 3560141) {
                    if (hashCode == 1191572447 && valueOf.equals("selector")) {
                        c = 0;
                    }
                } else if (valueOf.equals(AopConstants.TIME_KEY)) {
                    c = 1;
                }
            } else if (valueOf.equals("date")) {
                c = 2;
            }
            if (c == 0) {
                m52161a(map.get(ChannelActivity.f32218b), bVar);
            } else if (c == 1) {
                m52158b(map.get(C6639b.f21503L), map.get(C6639b.f21504M), bVar);
            } else if (c == 2) {
                m52160a(map.get(C6639b.f21503L), map.get(C6639b.f21504M), bVar);
            }
        }
    }

    /* renamed from: a */
    private void m52160a(Object obj, final Object obj2, final Plugin.AbstractC5681b bVar) {
        final Date date;
        if (obj == null || obj.equals("")) {
            HashMap hashMap = new HashMap();
            hashMap.put(C16398a.f51290X, false);
            bVar.response(hashMap);
            return;
        }
        final SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date date2 = new Date();
        try {
            date = simpleDateFormat.parse(obj.toString());
        } catch (ParseException e) {
            e.printStackTrace();
            date = date2;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        DatePickerDialog datePickerDialog = new DatePickerDialog(getWebViewFragment().getContext(), 0, new DatePickerDialog.OnDateSetListener() { // from class: com.gen.mh.webapp_extensions.plugins.i.1
            @Override // android.app.DatePickerDialog.OnDateSetListener
            public void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
                Date parse;
                String str = i + C16737c.f52603s + (i2 + 1) + C16737c.f52603s + i3;
                HashMap hashMap2 = new HashMap();
                HashMap hashMap3 = new HashMap();
                try {
                    parse = simpleDateFormat.parse(str);
                    hashMap2.put(C16398a.f51290X, true);
                } catch (ParseException e2) {
                    e2.printStackTrace();
                    hashMap2.put(C16398a.f51290X, false);
                    hashMap3.put("type", C16398a.f51289W);
                }
                if (date.getTime() > parse.getTime() || parse.getTime() > simpleDateFormat.parse(obj2.toString()).getTime()) {
                    Toast.makeText(C5320i.this.getWebViewFragment().getContext(), "请选择正确的日期", 0).show();
                    hashMap3.put("type", C16398a.f51289W);
                    return;
                }
                hashMap3.put("type", "change");
                hashMap3.put("value", simpleDateFormat.format(parse));
                hashMap2.put("data", hashMap3);
                bVar.response(hashMap2);
            }
        }, calendar.get(1), calendar.get(2), calendar.get(5));
        datePickerDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.gen.mh.webapp_extensions.plugins.i.2
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                HashMap hashMap2 = new HashMap();
                hashMap2.put("type", C16398a.f51289W);
                HashMap hashMap3 = new HashMap();
                hashMap3.put(C16398a.f51290X, true);
                hashMap3.put("data", hashMap2);
                bVar.response(hashMap3);
            }
        });
        datePickerDialog.show();
    }

    /* renamed from: b */
    private void m52158b(Object obj, final Object obj2, final Plugin.AbstractC5681b bVar) {
        Date date;
        if (obj == null || obj.equals("")) {
            HashMap hashMap = new HashMap();
            hashMap.put(C16398a.f51290X, false);
            bVar.response(hashMap);
            return;
        }
        final SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm");
        Date date2 = new Date();
        try {
            date = simpleDateFormat.parse(obj.toString());
        } catch (ParseException e) {
            e.printStackTrace();
            date = date2;
        }
        final Date date3 = date;
        TimePickerDialog timePickerDialog = new TimePickerDialog(getWebViewFragment().getContext(), 0, new TimePickerDialog.OnTimeSetListener() { // from class: com.gen.mh.webapp_extensions.plugins.i.3
            @Override // android.app.TimePickerDialog.OnTimeSetListener
            public void onTimeSet(TimePicker timePicker, int i, int i2) {
                Date parse;
                String str = i + C16737c.f52579I + i2;
                HashMap hashMap2 = new HashMap();
                HashMap hashMap3 = new HashMap();
                try {
                    parse = simpleDateFormat.parse(str);
                    hashMap3.put(C16398a.f51290X, true);
                } catch (ParseException e2) {
                    e2.printStackTrace();
                    hashMap3.put(C16398a.f51290X, false);
                    hashMap2.put("type", C16398a.f51289W);
                }
                if (date3.getTime() > parse.getTime() || parse.getTime() > simpleDateFormat.parse(obj2.toString()).getTime()) {
                    Toast.makeText(C5320i.this.getWebViewFragment().getContext(), "请选择正确的时间", 0).show();
                    hashMap2.put("type", C16398a.f51289W);
                    return;
                }
                hashMap2.put("type", "change");
                hashMap2.put("value", simpleDateFormat.format(parse));
                hashMap3.put("data", hashMap2);
                bVar.response(hashMap3);
            }
        }, date.getHours(), date.getMinutes(), true);
        timePickerDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.gen.mh.webapp_extensions.plugins.i.4
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                HashMap hashMap2 = new HashMap();
                hashMap2.put("type", C16398a.f51289W);
                HashMap hashMap3 = new HashMap();
                hashMap3.put(C16398a.f51290X, true);
                hashMap3.put("data", hashMap2);
                bVar.response(hashMap3);
            }
        });
        timePickerDialog.show();
    }

    /* renamed from: a */
    private void m52161a(Object obj, final Plugin.AbstractC5681b bVar) {
        if (obj != null) {
            List<String> list = (List) obj;
            if (this.f15708a == null) {
                this.f15708a = new DialogC5519b(getWebViewFragment().getContext());
                this.f15708a.m51989a(new AbstractC5522c() { // from class: com.gen.mh.webapp_extensions.plugins.i.5
                    @Override // com.gen.p172mh.webapp_extensions.views.p178a.AbstractC5522c
                    /* renamed from: a */
                    public void mo51985a(int i, String str) {
                        HashMap hashMap = new HashMap();
                        hashMap.put("type", "change");
                        hashMap.put("value", Integer.valueOf(i));
                        HashMap hashMap2 = new HashMap();
                        hashMap2.put(C16398a.f51290X, true);
                        hashMap2.put("data", hashMap);
                        bVar.response(hashMap2);
                    }

                    @Override // com.gen.p172mh.webapp_extensions.views.p178a.AbstractC5522c
                    /* renamed from: a */
                    public void mo51986a() {
                        HashMap hashMap = new HashMap();
                        hashMap.put("type", C16398a.f51289W);
                        HashMap hashMap2 = new HashMap();
                        hashMap2.put(C16398a.f51290X, true);
                        hashMap2.put("data", hashMap);
                        bVar.response(hashMap2);
                    }
                });
            }
            this.f15708a.show();
            this.f15708a.m51988a(list);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put(C16398a.f51290X, false);
        bVar.response(hashMap);
    }
}
