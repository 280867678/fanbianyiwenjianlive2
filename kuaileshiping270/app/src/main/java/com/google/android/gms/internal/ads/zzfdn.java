package com.google.android.gms.internal.ads;

import android.util.JsonReader;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.gms.ads.internal.util.zzby;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class zzfdn {
    public final String zzA;
    public final zzcgc zzB;
    public final String zzC;
    public final JSONObject zzD;
    public final JSONObject zzE;
    public final String zzF;
    public final boolean zzG;
    public final boolean zzH;
    public final boolean zzI;
    public final boolean zzJ;
    public final boolean zzK;
    public final boolean zzL;
    public final boolean zzM;
    public final int zzN;
    public final int zzO;
    public final boolean zzP;
    public final boolean zzQ;
    public final String zzR;
    public final zzfei zzS;
    public final boolean zzT;
    public final boolean zzU;
    public final int zzV;
    public final String zzW;
    public final int zzX;
    public final String zzY;
    public final boolean zzZ;
    public final List<String> zza;
    public final zzcby zzaa;
    public final boolean zzab;
    @Nullable
    public final zzbfk zzac;
    public final String zzad;
    public final boolean zzae;
    public final JSONObject zzaf;
    public final boolean zzag;
    public final JSONObject zzah;
    public final boolean zzai;
    @Nullable
    public final String zzaj;
    public final boolean zzak;
    public final int zzb;
    public final List<String> zzc;
    public final List<String> zzd;
    public final List<String> zze;
    public final int zzf;
    public final List<String> zzg;
    public final List<String> zzh;
    public final List<String> zzi;
    public final List<String> zzj;
    public final String zzk;
    public final String zzl;
    @Nullable
    public final zzces zzm;
    public final List<String> zzn;
    public final List<String> zzo;
    public final List<String> zzp;
    public final List<String> zzq;
    public final int zzr;
    public final List<zzfdo> zzs;
    @Nullable
    public final zzfds zzt;
    public final List<String> zzu;
    public final List<zzfdo> zzv;
    public final JSONObject zzw;
    public final String zzx;
    public final String zzy;
    public final String zzz;

    /* JADX WARN: Multi-variable type inference failed */
    public zzfdn(JsonReader jsonReader) throws IllegalStateException, IOException, JSONException, NumberFormatException {
        List<String> list;
        List<String> list2;
        char c;
        List<String> emptyList = Collections.emptyList();
        List<String> emptyList2 = Collections.emptyList();
        List<String> emptyList3 = Collections.emptyList();
        List<String> emptyList4 = Collections.emptyList();
        List<String> emptyList5 = Collections.emptyList();
        Collections.emptyList();
        List<String> emptyList6 = Collections.emptyList();
        List<String> emptyList7 = Collections.emptyList();
        List<String> emptyList8 = Collections.emptyList();
        List<String> emptyList9 = Collections.emptyList();
        List<String> emptyList10 = Collections.emptyList();
        List<String> emptyList11 = Collections.emptyList();
        List<zzfdo> emptyList12 = Collections.emptyList();
        List<String> emptyList13 = Collections.emptyList();
        List<zzfdo> emptyList14 = Collections.emptyList();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        JSONObject jSONObject6 = new JSONObject();
        List zzo = zzfss.zzo();
        jsonReader.beginObject();
        zzfds zzfdsVar = null;
        JSONObject jSONObject7 = jSONObject2;
        JSONObject jSONObject8 = jSONObject3;
        JSONObject jSONObject9 = jSONObject4;
        JSONObject jSONObject10 = jSONObject5;
        JSONObject jSONObject11 = jSONObject6;
        List list3 = zzo;
        zzcgc zzcgcVar = null;
        zzcby zzcbyVar = null;
        zzbfk zzbfkVar = null;
        String str = null;
        String str2 = "";
        String str3 = str2;
        String str4 = str3;
        String str5 = str4;
        String str6 = str5;
        String str7 = str6;
        String str8 = str7;
        String str9 = str8;
        String str10 = str9;
        String str11 = str10;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        int i2 = -1;
        int i3 = 0;
        boolean z8 = false;
        boolean z9 = false;
        boolean z10 = false;
        int i4 = 0;
        int i5 = -1;
        boolean z11 = false;
        boolean z12 = true;
        boolean z13 = false;
        boolean z14 = false;
        boolean z15 = false;
        boolean z16 = false;
        boolean z17 = false;
        List<String> list4 = emptyList11;
        List<zzfdo> list5 = emptyList12;
        List<String> list6 = emptyList13;
        List<zzfdo> list7 = emptyList14;
        JSONObject jSONObject12 = jSONObject;
        zzces zzcesVar = null;
        String str12 = str11;
        String str13 = str12;
        int i6 = 0;
        int i7 = 0;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            String str14 = nextName == null ? "" : nextName;
            switch (str14.hashCode()) {
                case -1980587809:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("debug_signals")) {
                        c = 29;
                        break;
                    }
                    c = 65535;
                    break;
                case -1965512151:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("omid_settings")) {
                        c = '*';
                        break;
                    }
                    c = 65535;
                    break;
                case -1812055556:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("play_prewarm_options")) {
                        c = '2';
                        break;
                    }
                    c = 65535;
                    break;
                case -1662989631:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("is_interscroller")) {
                        c = '6';
                        break;
                    }
                    c = 65535;
                    break;
                case -1620470467:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("backend_query_id")) {
                        c = '0';
                        break;
                    }
                    c = 65535;
                    break;
                case -1550155393:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("nofill_urls")) {
                        c = 14;
                        break;
                    }
                    c = 65535;
                    break;
                case -1440104884:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("is_custom_close_blocked")) {
                        c = '$';
                        break;
                    }
                    c = 65535;
                    break;
                case -1439500848:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("orientation")) {
                        c = WebvttCueParser.CHAR_AMPERSAND;
                        break;
                    }
                    c = 65535;
                    break;
                case -1428969291:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("enable_omid")) {
                        c = '(';
                        break;
                    }
                    c = 65535;
                    break;
                case -1406227629:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("buffer_click_url_as_ready_to_ping")) {
                        c = '?';
                        break;
                    }
                    c = 65535;
                    break;
                case -1403779768:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("showable_impression_type")) {
                        c = '-';
                        break;
                    }
                    c = 65535;
                    break;
                case -1375413093:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("ad_cover")) {
                        c = '7';
                        break;
                    }
                    c = 65535;
                    break;
                case -1360811658:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("ad_sizes")) {
                        c = 20;
                        break;
                    }
                    c = 65535;
                    break;
                case -1306015996:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("adapters")) {
                        c = 21;
                        break;
                    }
                    c = 65535;
                    break;
                case -1303332046:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("test_mode_enabled")) {
                        c = '#';
                        break;
                    }
                    c = 65535;
                    break;
                case -1289032093:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("extras")) {
                        c = 30;
                        break;
                    }
                    c = 65535;
                    break;
                case -1240082064:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("ad_event_value")) {
                        c = '4';
                        break;
                    }
                    c = 65535;
                    break;
                case -1234181075:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("allow_pub_rendered_attribution")) {
                        c = 31;
                        break;
                    }
                    c = 65535;
                    break;
                case -1168140544:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("presentation_error_urls")) {
                        c = 15;
                        break;
                    }
                    c = 65535;
                    break;
                case -1152230954:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("ad_type")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case -1146534047:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("is_scroll_aware")) {
                        c = ',';
                        break;
                    }
                    c = 65535;
                    break;
                case -1115838944:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("fill_urls")) {
                        c = '\r';
                        break;
                    }
                    c = 65535;
                    break;
                case -1081936678:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("allocation_id")) {
                        c = 22;
                        break;
                    }
                    c = 65535;
                    break;
                case -1078050970:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("video_complete_urls")) {
                        c = '\t';
                        break;
                    }
                    c = 65535;
                    break;
                case -1051269058:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("active_view")) {
                        c = 26;
                        break;
                    }
                    c = 65535;
                    break;
                case -982608540:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("valid_from_timestamp")) {
                        c = 11;
                        break;
                    }
                    c = 65535;
                    break;
                case -776859333:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("click_urls")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case -544216775:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("safe_browsing")) {
                        c = 27;
                        break;
                    }
                    c = 65535;
                    break;
                case -437057161:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("imp_urls")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case -404433734:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("rtb_native_required_assets")) {
                        c = ':';
                        break;
                    }
                    c = 65535;
                    break;
                case -404326515:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("render_timeout_ms")) {
                        c = '\'';
                        break;
                    }
                    c = 65535;
                    break;
                case -397704715:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("ad_close_time_ms")) {
                        c = '.';
                        break;
                    }
                    c = 65535;
                    break;
                case -388807511:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("content_url")) {
                        c = WebvttCueParser.CHAR_LESS_THAN;
                        break;
                    }
                    c = 65535;
                    break;
                case -369773488:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("is_close_button_enabled")) {
                        c = '3';
                        break;
                    }
                    c = 65535;
                    break;
                case -213449460:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("force_disable_hardware_acceleration")) {
                        c = '=';
                        break;
                    }
                    c = 65535;
                    break;
                case -213424028:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("watermark")) {
                        c = WebvttCueParser.CHAR_SLASH;
                        break;
                    }
                    c = 65535;
                    break;
                case -180214626:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("native_required_asset_viewability")) {
                        c = WebvttCueParser.CHAR_SEMI_COLON;
                        break;
                    }
                    c = 65535;
                    break;
                case -154616268:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("is_offline_ad")) {
                        c = '9';
                        break;
                    }
                    c = 65535;
                    break;
                case -29338502:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("allow_custom_click_gesture")) {
                        c = '!';
                        break;
                    }
                    c = 65535;
                    break;
                case 3107:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("ad")) {
                        c = 19;
                        break;
                    }
                    c = 65535;
                    break;
                case 3355:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("id")) {
                        c = 24;
                        break;
                    }
                    c = 65535;
                    break;
                case 3076010:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("data")) {
                        c = 23;
                        break;
                    }
                    c = 65535;
                    break;
                case 63195984:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("render_test_label")) {
                        c = '\"';
                        break;
                    }
                    c = 65535;
                    break;
                case 107433883:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("qdata")) {
                        c = 25;
                        break;
                    }
                    c = 65535;
                    break;
                case 230323073:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("ad_load_urls")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 418392395:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("is_closable_area_disabled")) {
                        c = '%';
                        break;
                    }
                    c = 65535;
                    break;
                case 549176928:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("presentation_error_timeout_ms")) {
                        c = 17;
                        break;
                    }
                    c = 65535;
                    break;
                case 597473788:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("debug_dialog_string")) {
                        c = 28;
                        break;
                    }
                    c = 65535;
                    break;
                case 673261304:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("reward_granted_urls")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 754887508:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("container_sizes")) {
                        c = 18;
                        break;
                    }
                    c = 65535;
                    break;
                case 791122864:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("impression_type")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 1010584092:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("transaction_id")) {
                        c = '\n';
                        break;
                    }
                    c = 65535;
                    break;
                case 1100650276:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("rewards")) {
                        c = '\f';
                        break;
                    }
                    c = 65535;
                    break;
                case 1186014765:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("cache_hit_urls")) {
                        c = WebvttCueParser.CHAR_GREATER_THAN;
                        break;
                    }
                    c = 65535;
                    break;
                case 1321720943:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("allow_pub_owned_ad_view")) {
                        c = WebvttCueParser.CHAR_SPACE;
                        break;
                    }
                    c = 65535;
                    break;
                case 1637553475:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("bid_response")) {
                        c = ')';
                        break;
                    }
                    c = 65535;
                    break;
                case 1638957285:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("video_start_urls")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 1686319423:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("ad_network_class_name")) {
                        c = '8';
                        break;
                    }
                    c = 65535;
                    break;
                case 1688341040:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("video_reward_urls")) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                case 1799285870:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("use_third_party_container_height")) {
                        c = '1';
                        break;
                    }
                    c = 65535;
                    break;
                case 1839650832:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("renderers")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 1875425491:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("is_analytics_logging_enabled")) {
                        c = '+';
                        break;
                    }
                    c = 65535;
                    break;
                case 2068142375:
                    list = emptyList9;
                    list2 = emptyList10;
                    if (str14.equals("rule_line_external_id")) {
                        c = '5';
                        break;
                    }
                    c = 65535;
                    break;
                case 2072888499:
                    list2 = emptyList10;
                    list = emptyList9;
                    if (str14.equals("manual_tracking_urls")) {
                        c = 16;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    list = emptyList9;
                    list2 = emptyList10;
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    emptyList = zzby.zzd(jsonReader);
                    break;
                case 1:
                    i6 = zzb(jsonReader.nextString());
                    break;
                case 2:
                    emptyList2 = zzby.zzd(jsonReader);
                    break;
                case 3:
                    emptyList3 = zzby.zzd(jsonReader);
                    break;
                case 4:
                    emptyList4 = zzby.zzd(jsonReader);
                    break;
                case 5:
                    i7 = zzc(jsonReader.nextInt());
                    break;
                case 6:
                    emptyList5 = zzby.zzd(jsonReader);
                    break;
                case 7:
                    zzby.zzd(jsonReader);
                    break;
                case '\b':
                    emptyList6 = zzby.zzd(jsonReader);
                    break;
                case '\t':
                    emptyList7 = zzby.zzd(jsonReader);
                    break;
                case '\n':
                    str13 = jsonReader.nextString();
                    break;
                case 11:
                    str12 = jsonReader.nextString();
                    break;
                case '\f':
                    zzcesVar = zzces.zza(zzby.zze(jsonReader));
                    break;
                case '\r':
                    emptyList8 = zzby.zzd(jsonReader);
                    break;
                case 14:
                    emptyList9 = zzby.zzd(jsonReader);
                    continue;
                    emptyList10 = list2;
                case 15:
                    list2 = zzby.zzd(jsonReader);
                    break;
                case 16:
                    list4 = zzby.zzd(jsonReader);
                    break;
                case 17:
                    i = jsonReader.nextInt();
                    break;
                case 18:
                    list5 = zzfdo.zza(jsonReader);
                    break;
                case 19:
                    zzfdsVar = new zzfds(jsonReader);
                    break;
                case 20:
                    list7 = zzfdo.zza(jsonReader);
                    break;
                case 21:
                    list6 = zzby.zzd(jsonReader);
                    break;
                case 22:
                    str2 = jsonReader.nextString();
                    break;
                case 23:
                    jSONObject12 = zzby.zzh(jsonReader);
                    break;
                case 24:
                    str3 = jsonReader.nextString();
                    break;
                case 25:
                    str4 = jsonReader.nextString();
                    break;
                case 26:
                    str5 = zzby.zzh(jsonReader).toString();
                    break;
                case 27:
                    zzcgcVar = zzcgc.zza(zzby.zzh(jsonReader));
                    break;
                case 28:
                    str6 = jsonReader.nextString();
                    break;
                case 29:
                    jSONObject7 = zzby.zzh(jsonReader);
                    break;
                case 30:
                    jSONObject8 = zzby.zzh(jsonReader);
                    break;
                case 31:
                    z = jsonReader.nextBoolean();
                    break;
                case ' ':
                    z2 = jsonReader.nextBoolean();
                    break;
                case '!':
                    z3 = jsonReader.nextBoolean();
                    break;
                case '\"':
                    z4 = jsonReader.nextBoolean();
                    break;
                case '#':
                    z5 = jsonReader.nextBoolean();
                    break;
                case '$':
                    z6 = jsonReader.nextBoolean();
                    break;
                case '%':
                    z7 = jsonReader.nextBoolean();
                    break;
                case '&':
                    i2 = zzd(jsonReader.nextString());
                    break;
                case '\'':
                    i3 = jsonReader.nextInt();
                    break;
                case '(':
                    z8 = jsonReader.nextBoolean();
                    break;
                case ')':
                    str7 = jsonReader.nextString();
                    break;
                case '*':
                    jSONObject9 = zzby.zzh(jsonReader);
                    break;
                case '+':
                    z9 = jsonReader.nextBoolean();
                    break;
                case ',':
                    z10 = jsonReader.nextBoolean();
                    break;
                case '-':
                    i4 = jsonReader.nextInt();
                    break;
                case '.':
                    i5 = jsonReader.nextInt();
                    break;
                case '/':
                    str8 = jsonReader.nextString();
                    break;
                case '0':
                    str9 = jsonReader.nextString();
                    break;
                case '1':
                    z11 = jsonReader.nextBoolean();
                    break;
                case '2':
                    zzcbyVar = zzcby.zza(zzby.zzh(jsonReader));
                    break;
                case '3':
                    z12 = jsonReader.nextBoolean();
                    break;
                case '4':
                    zzbfkVar = zzbfk.zza(zzby.zzh(jsonReader));
                    break;
                case '5':
                    str10 = jsonReader.nextString();
                    break;
                case '6':
                    z13 = jsonReader.nextBoolean();
                    break;
                case '7':
                    jSONObject10 = zzby.zzh(jsonReader);
                    break;
                case '8':
                    str11 = jsonReader.nextString();
                    break;
                case '9':
                    z14 = jsonReader.nextBoolean();
                    break;
                case ':':
                    jSONObject11 = zzby.zzh(jsonReader);
                    break;
                case ';':
                    z15 = jsonReader.nextBoolean();
                    break;
                case '<':
                    str = jsonReader.nextString();
                    break;
                case '=':
                    z16 = jsonReader.nextBoolean();
                    break;
                case '>':
                    list3 = zzby.zzd(jsonReader);
                    break;
                case '?':
                    z17 = jsonReader.nextBoolean();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
            emptyList9 = list;
            emptyList10 = list2;
        }
        jsonReader.endObject();
        this.zza = emptyList;
        this.zzb = i6;
        this.zzc = emptyList2;
        this.zzd = emptyList3;
        this.zzg = emptyList4;
        this.zzf = i7;
        this.zzh = emptyList5;
        this.zzi = emptyList6;
        this.zzj = emptyList7;
        this.zzk = str13;
        this.zzl = str12;
        this.zzm = zzcesVar;
        this.zzn = emptyList8;
        this.zzo = emptyList9;
        this.zzp = emptyList10;
        this.zzq = list4;
        this.zzr = i;
        this.zzs = list5;
        this.zzt = zzfdsVar;
        this.zzu = list6;
        this.zzv = list7;
        this.zzx = str2;
        this.zzw = jSONObject12;
        this.zzy = str3;
        this.zzz = str4;
        this.zzA = str5;
        this.zzB = zzcgcVar;
        this.zzC = str6;
        this.zzD = jSONObject7;
        this.zzE = jSONObject8;
        this.zzG = z;
        this.zzH = z2;
        this.zzI = z3;
        this.zzJ = z4;
        this.zzK = z5;
        this.zzL = z6;
        this.zzM = z7;
        this.zzN = i2;
        this.zzO = i3;
        this.zzQ = z8;
        this.zzR = str7;
        this.zzS = new zzfei(jSONObject9);
        this.zzT = z9;
        this.zzU = z10;
        this.zzV = i4;
        this.zzW = str8;
        this.zzX = i5;
        this.zzY = str9;
        this.zzZ = z11;
        this.zzaa = zzcbyVar;
        this.zzab = z12;
        this.zzac = zzbfkVar;
        this.zzad = str10;
        this.zzae = z13;
        this.zzaf = jSONObject10;
        this.zzF = str11;
        this.zzag = z14;
        this.zzah = jSONObject11;
        this.zzai = z15;
        this.zzaj = str;
        this.zzak = z16;
        this.zze = list3;
        this.zzP = z17;
    }

    public static String zza(int i) {
        switch (i) {
            case 1:
                return "BANNER";
            case 2:
                return "INTERSTITIAL";
            case 3:
                return "NATIVE_EXPRESS";
            case 4:
                return "NATIVE";
            case 5:
                return "REWARDED";
            case 6:
                return "APP_OPEN_AD";
            case 7:
                return "REWARDED_INTERSTITIAL";
            default:
                return "UNKNOWN";
        }
    }

    public static int zzb(String str) {
        if ("banner".equals(str)) {
            return 1;
        }
        if ("interstitial".equals(str)) {
            return 2;
        }
        if ("native_express".equals(str)) {
            return 3;
        }
        if ("native".equals(str)) {
            return 4;
        }
        if ("rewarded".equals(str)) {
            return 5;
        }
        if ("app_open_ad".equals(str) || "app_open_ad_v2".equals(str)) {
            return 6;
        }
        return "rewarded_interstitial".equals(str) ? 7 : 0;
    }

    public static int zzc(int i) {
        if (i == 0 || i == 1) {
            return i;
        }
        return 0;
    }

    public static final int zzd(String str) {
        if ("landscape".equalsIgnoreCase(str)) {
            return 6;
        }
        return "portrait".equalsIgnoreCase(str) ? 7 : -1;
    }
}
