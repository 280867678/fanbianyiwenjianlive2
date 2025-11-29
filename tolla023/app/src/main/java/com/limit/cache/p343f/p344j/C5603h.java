package com.limit.cache.p343f.p344j;

import com.limit.cache.ApplicationC5437b;
import com.limit.cache.bean.ChatMessageEvent;
import com.limit.cache.bean.ChatNoJoinRoomEvent;
import com.limit.cache.bean.ConfigEntity;
import com.limit.cache.bean.chat.msg.ReceiptItemBean;
import com.limit.cache.p341d.C5479l;
import java.net.URLEncoder;
import java.util.HashMap;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1474g;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.f.j.h */
/* loaded from: classes.dex */
public final class C5603h {

    /* renamed from: a */
    public static final C5603h f23433a = new C5603h();

    /* renamed from: b */
    private static HashMap<Integer, ReceiptItemBean> f23434b = new HashMap<>();

    /* renamed from: c */
    private static String f23435c;

    static {
        f23435c = "";
        ConfigEntity m8256f = C5479l.m8256f();
        f23435c = m8256f == null ? null : m8256f.getChat_ws_url();
    }

    private C5603h() {
    }

    /* renamed from: a */
    public final boolean m7813a(int i, int i2, int i3, String str) {
        C7603l.m1980e(str, "user_nickname");
        boolean m7812b = m7812b();
        StringBuilder sb = new StringBuilder();
        sb.append("{\n    \"type\": \"forbidden\",\n    \"data\": {\n        \"user_id\": ");
        sb.append(i2);
        sb.append(",\n        \"optype\": ");
        sb.append(i3);
        sb.append(",\n        \"user_nickname\": \"");
        sb.append(str);
        sb.append("\"    }\n}");
        return m7812b && C5601g.m7818o(f23435c).m7814s(sb.toString());
    }

    /* renamed from: b */
    public final boolean m7812b() {
        f23434b = C5479l.m8250l();
        ConfigEntity m8256f = C5479l.m8256f();
        String chat_ws_url = m8256f == null ? null : m8256f.getChat_ws_url();
        f23435c = chat_ws_url;
        boolean z = true;
        if ((chat_ws_url == null || chat_ws_url.length() == 0) || ApplicationC5437b.f23061h.m15534l()) {
            return false;
        }
        String userId = ApplicationC5437b.f23061h.m15538h().getUserId();
        String token = ApplicationC5437b.f23061h.m15538h().getToken();
        String str = ((Object) f23435c) + "?uid=" + ((Object) userId) + "&token=" + ((Object) token);
        f23435c = str;
        EnumC5597c m7817p = C5601g.m7818o(str).m7817p();
        if (m7817p != EnumC5597c.Open) {
            z = false;
        }
        if (m7817p != null && !z) {
            C5601g.m7818o(f23435c).m7816q();
            C1474g.f6864a.m21704a("服务器异常,掉线了,正在尝试重连中...");
            C8162c.m177c().m168l(new ChatNoJoinRoomEvent(0));
        }
        C1474g.f6864a.m21703b("WebSocket检查状态是否链接", m7817p + "\nmChatWsUrl==" + ((Object) f23435c));
        return z;
    }

    /* renamed from: c */
    public final boolean m7811c() {
        HashMap<Integer, ReceiptItemBean> hashMap = f23434b;
        if (hashMap != null) {
            hashMap.clear();
        }
        return C5601g.m7818o(f23435c).m7819n();
    }

    /* renamed from: d */
    public final void m7810d(int i) {
        m7812b();
        C5601g.m7818o(f23435c).m7814s("{\n    \"type\": \"back_room\"\n}");
    }

    /* renamed from: e */
    public final HashMap<Integer, ReceiptItemBean> m7809e() {
        return f23434b;
    }

    /* renamed from: f */
    public final void m7808f() {
    }

    /* renamed from: g */
    public final boolean m7807g(int i) {
        boolean m7812b = m7812b();
        StringBuilder sb = new StringBuilder();
        sb.append("{\n    \"type\": \"invite\",\n    \"data\": {\n        \"user_id\": ");
        sb.append(i);
        sb.append("\n    }\n}");
        return m7812b && C5601g.m7818o(f23435c).m7814s(sb.toString());
    }

    /* renamed from: h */
    public final boolean m7806h(int i) {
        boolean m7812b = m7812b();
        StringBuilder sb = new StringBuilder();
        sb.append("{\n    \"type\": \"enter\",\n    \"data\": {\n        \"room_id\": ");
        sb.append(i);
        sb.append("\n    }\n}");
        return m7812b && C5601g.m7818o(f23435c).m7814s(sb.toString());
    }

    /* renamed from: i */
    public final boolean m7805i(int i, int i2) {
        boolean m7812b = m7812b();
        StringBuilder sb = new StringBuilder();
        sb.append("{\n    \"type\": \"invite_reback\",\n    \"data\": {\n        \"status\": ");
        sb.append(i2);
        sb.append(",\n        \"room_id\": ");
        sb.append(i);
        sb.append("\n    }\n}");
        return m7812b && C5601g.m7818o(f23435c).m7814s(sb.toString());
    }

    /* renamed from: j */
    public final void m7804j(int i, Integer num, int i2) {
        m7812b();
        C5601g.m7818o(f23435c).m7814s("{\n    \"type\": \"private_log\",\n    \"data\": {\n        \"from_id\": " + i + ",\n        \"maxid\": " + num + ",\n        \"row\": " + i2 + "\n    }\n}");
    }

    /* renamed from: k */
    public final boolean m7803k(int i, String str) {
        C7603l.m1980e(str, "content");
        boolean m7812b = m7812b();
        String avatar = ApplicationC5437b.f23061h.m15538h().getAvatar();
        String nick_name = ApplicationC5437b.f23061h.m15538h().getNick_name();
        int sex = ApplicationC5437b.f23061h.m15538h().getSex();
        StringBuilder sb = new StringBuilder();
        sb.append("{\n    \"type\": \"send_to_group\",\n    \"data\": {\n        \"to_room_id\": ");
        sb.append(i);
        sb.append(",\n        \"content\": \"");
        sb.append((Object) URLEncoder.encode(str, "UTF-8"));
        sb.append("\",\n        \"my_avatar\": \"");
        sb.append((Object) avatar);
        sb.append("\",\n        \"my_nickname\": \"");
        sb.append((Object) nick_name);
        sb.append("\",\n        \"my_sex\": \"");
        sb.append(sex);
        sb.append("\"\n    }\n}");
        return m7812b && C5601g.m7818o(f23435c).m7814s(sb.toString());
    }

    /* renamed from: l */
    public final boolean m7802l(int i, String str) {
        C7603l.m1980e(str, "content");
        boolean m7812b = m7812b();
        String avatar = ApplicationC5437b.f23061h.m15538h().getAvatar();
        String nick_name = ApplicationC5437b.f23061h.m15538h().getNick_name();
        int sex = ApplicationC5437b.f23061h.m15538h().getSex();
        StringBuilder sb = new StringBuilder();
        sb.append("{\n    \"type\": \"send_to_user\",\n    \"data\": {\n        \"to_user_id\": ");
        sb.append(i);
        sb.append(",\n        \"content\": \"");
        sb.append((Object) URLEncoder.encode(str, "UTF-8"));
        sb.append("\",\n        \"my_avatar\": \"");
        sb.append((Object) avatar);
        sb.append("\",\n        \"my_nickname\": \"");
        sb.append((Object) nick_name);
        sb.append("\",\n        \"my_sex\": \"");
        sb.append(sex);
        sb.append("\"\n    }\n}");
        return m7812b && C5601g.m7818o(f23435c).m7814s(sb.toString());
    }

    /* renamed from: m */
    public final void m7801m(HashMap<Integer, ReceiptItemBean> hashMap) {
        f23434b = hashMap;
    }

    /* renamed from: n */
    public final void m7800n() {
        f23434b = C5479l.m8250l();
        C5479l.f23177a.m8271G(f23434b);
        C8162c.m177c().m168l(new ChatMessageEvent(null));
    }
}
