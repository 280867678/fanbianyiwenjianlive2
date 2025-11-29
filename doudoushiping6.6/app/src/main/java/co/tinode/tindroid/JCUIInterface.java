package co.tinode.tindroid;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.CountDownTimer;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.util.Log;
import co.tinode.tindroid.JCUITemplateUtil;
import co.tinode.tindroid.widgets.DialogUtil;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.PromisedReply;
import co.tinode.tinodesdk.Tinode;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.basic.network.NetUtil;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import co.tinode.tinodesdk.listener.JcOperateListener;
import co.tinode.tinodesdk.model.Drafty;
import co.tinode.tinodesdk.model.JCMallData;
import co.tinode.tinodesdk.model.JCMyOrderData;
import co.tinode.tinodesdk.model.JCPayTypeData;
import co.tinode.tinodesdk.model.JCSkuPrice;
import co.tinode.tinodesdk.model.ServerMessage;
import co.tinode.tinodesdk.model.TopicData;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.C7061b;
import com.google.zxing.qrcode.C7206b;
import com.umeng.socialize.net.dplus.C16398a;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class JCUIInterface {
    public static final int SEND_TYPE_PAYTYPE_LIST = 7;
    public static final int SEND_TYPE_PAYTYPE_LIST_FAST = 17;
    public static final int SEND_TYPE_PAYTYPE_ORDER_CANCLE = 4;
    public static final int SEND_TYPE_PAYTYPE_SELECT = 3;
    public static final int SEND_TYPE_PAYTYPE_SELECT_FAST = 13;
    public static final int SEND_TYPE_UPLOAD_PLUGIN = 5;
    public static final int SEND_TYPE_UPLOAD_PLUGIN_FAST = 15;
    public static final String TAG = "co.tinode.tindroid.JCUIInterface";
    public static final String TIME_FORMAT_DATE = "yyyy.MM.dd";
    public static final String TIME_FORMAT_HHmm = "HH:mm";
    public static final String TIME_FORMAT_LONG = "yyyy-MM-dd HH:mm:ss";
    public static final String TIME_FORMAT_MMdd = "MM.dd";
    public static JCUIInterface instance;
    public static final int[] mall_background_res = {C1528R.C1530drawable.ui_shape_item_goods_lefttop_1, C1528R.C1530drawable.ui_shape_item_goods_lefttop_2, C1528R.C1530drawable.ui_shape_item_goods_lefttop_3, C1528R.C1530drawable.ui_shape_item_goods_lefttop_4, C1528R.C1530drawable.ui_shape_item_goods_lefttop_5, C1528R.C1530drawable.ui_shape_item_goods_lefttop_6, C1528R.C1530drawable.ui_shape_item_goods_lefttop_7, C1528R.C1530drawable.ui_shape_item_goods_lefttop_8, C1528R.C1530drawable.ui_shape_item_goods_lefttop_9, C1528R.C1530drawable.ui_shape_item_goods_lefttop_10, 0};
    public static Map<String, JCPayTypeData> payWayMap;
    public static SimpleDateFormat sdfHHmm;
    public static SimpleDateFormat sdfLong;
    public static SimpleDateFormat sdfMMdd;
    public static SimpleDateFormat sdfyyyyMMdd;
    public JCMyOrderData jcMyOrderData;
    public HashMap<Integer, Integer> malBackroundMap;
    public CountDownTimer openMessageListTimer;
    public List<JCMyOrderData> orderList;
    public String orderCode = null;
    public String orderListTitle = null;
    public String mallHomeTitle = null;
    public boolean hasCreateOrder = false;

    /* renamed from: co.tinode.tindroid.JCUIInterface$5 */
    /* loaded from: classes2.dex */
    public class C12155 extends RequestCallback {
        public final /* synthetic */ Activity val$activity;
        public final /* synthetic */ String val$agentId;
        public final /* synthetic */ long val$amount;
        public final /* synthetic */ String val$appFlag;
        public final /* synthetic */ String val$appKey;
        public final /* synthetic */ String val$appSecret;
        public final /* synthetic */ String val$appUserId;
        public final /* synthetic */ RequestCallback val$requestCallback;
        public final /* synthetic */ String val$skuId;

        public C12155(RequestCallback requestCallback, Activity activity, String str, String str2, String str3, String str4, String str5, String str6, long j) {
            this.val$requestCallback = requestCallback;
            this.val$activity = activity;
            this.val$appFlag = str;
            this.val$appKey = str2;
            this.val$appSecret = str3;
            this.val$appUserId = str4;
            this.val$skuId = str5;
            this.val$agentId = str6;
            this.val$amount = j;
        }

        @Override // co.tinode.tinodesdk.http.RequestCallback
        public void onFailure(final int i, final String str, final ResponseBean responseBean) {
            String str2 = JCUIInterface.TAG;
            Log.e(str2, "下单失败" + i + str);
            this.val$activity.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.JCUIInterface.5.1
                @Override // java.lang.Runnable
                public void run() {
                    int i2 = i;
                    if (i2 == 777777) {
                        DialogUtil.showMuchOrderDialog(C12155.this.val$activity, "该代理超出最大订单量，可能造成订单处理缓慢，是否继续进行？", new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.JCUIInterface.5.1.1
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i3) {
                                C12155 r13 = C12155.this;
                                JCUIInterface.this.visualAdd(r13.val$activity, 2, r13.val$appFlag, r13.val$appKey, r13.val$appSecret, r13.val$appUserId, r13.val$skuId, r13.val$agentId, r13.val$amount, r13.val$requestCallback);
                            }
                        });
                        return;
                    }
                    RequestCallback requestCallback = C12155.this.val$requestCallback;
                    if (requestCallback != null) {
                        requestCallback.onFailure(i2, str, responseBean);
                        C12155.this.val$requestCallback.onFailure(i, str);
                    }
                }
            });
        }

        @Override // co.tinode.tinodesdk.http.RequestCallback
        public void onSuccess(ResponseBean responseBean) {
            RequestCallback requestCallback = this.val$requestCallback;
            if (requestCallback != null) {
                requestCallback.onSuccess(responseBean);
            }
        }
    }

    /* renamed from: co.tinode.tindroid.JCUIInterface$6 */
    /* loaded from: classes2.dex */
    public class C12186 extends RequestCallback {
        public final /* synthetic */ Activity val$activity;
        public final /* synthetic */ String val$agentId;
        public final /* synthetic */ long val$amount;
        public final /* synthetic */ String val$appFlag;
        public final /* synthetic */ String val$appKey;
        public final /* synthetic */ String val$appSecret;
        public final /* synthetic */ String val$appUserId;
        public final /* synthetic */ RequestCallback val$requestCallback;
        public final /* synthetic */ String val$skuId;

        public C12186(RequestCallback requestCallback, Activity activity, String str, String str2, String str3, String str4, String str5, String str6, long j) {
            this.val$requestCallback = requestCallback;
            this.val$activity = activity;
            this.val$appFlag = str;
            this.val$appKey = str2;
            this.val$appSecret = str3;
            this.val$appUserId = str4;
            this.val$skuId = str5;
            this.val$agentId = str6;
            this.val$amount = j;
        }

        @Override // co.tinode.tinodesdk.http.RequestCallback
        public void onFailure(final int i, final String str, final ResponseBean responseBean) {
            String str2 = JCUIInterface.TAG;
            Log.e(str2, "下单失败" + i + str);
            this.val$activity.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.JCUIInterface.6.1
                @Override // java.lang.Runnable
                public void run() {
                    int i2 = i;
                    if (i2 == 777777) {
                        DialogUtil.showMuchOrderDialog(C12186.this.val$activity, "该代理超出最大订单量，可能造成订单处理缓慢，是否继续进行？", new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.JCUIInterface.6.1.1
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i3) {
                                JCCoreHttpInterface jCCoreHttpInterface = JCCoreHttpInterface.getInstance();
                                C12186 r12 = C12186.this;
                                jCCoreHttpInterface.visualAdd(2, r12.val$appFlag, r12.val$appKey, r12.val$appSecret, r12.val$appUserId, r12.val$skuId, r12.val$agentId, r12.val$amount, r12.val$requestCallback);
                            }
                        });
                        return;
                    }
                    RequestCallback requestCallback = C12186.this.val$requestCallback;
                    if (requestCallback != null) {
                        requestCallback.onFailure(i2, str, responseBean);
                        C12186.this.val$requestCallback.onFailure(i, str);
                    }
                }
            });
        }

        @Override // co.tinode.tinodesdk.http.RequestCallback
        public void onSuccess(ResponseBean responseBean) {
            RequestCallback requestCallback = this.val$requestCallback;
            if (requestCallback != null) {
                requestCallback.onSuccess(responseBean);
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface JCOrderAddSimpleCallBack {
        void error(int i, String str);

        void success(HashMap<String, Object> hashMap);
    }

    public static String Int2OrderStatus(int i, int i2) {
        switch (i2) {
            case 1:
                return "进行中";
            case 2:
                return "已完成";
            case 3:
                return "已取消";
            case 4:
            default:
                return "已关闭";
            case 5:
                return "已超时";
            case 6:
                return "待审核";
            case 7:
                return "不通过";
            case 8:
                return "已充值";
        }
    }

    public static String Int2OrderStatusCopyWriting(int i, int i2) {
        switch (i2) {
            case 1:
                return "订单进行中";
            case 2:
                return "订单已完成";
            case 3:
                return "订单已取消";
            case 4:
                return "订单已关闭";
            case 5:
                return "订单已超时";
            case 6:
                return "订单待审核";
            case 7:
                return "订单不通过";
            case 8:
                return "订单已充值";
            default:
                return "当前订单状态已变更";
        }
    }

    public static int Int2OrderStatusTextColor(int i) {
        switch (i) {
            case 1:
                return Color.parseColor("#22BB43");
            case 2:
                return Color.parseColor("#999999");
            case 3:
                return Color.parseColor("#999999");
            case 4:
                return Color.parseColor("#999999");
            case 5:
                return Color.parseColor("#999999");
            case 6:
                return Color.parseColor("#22BB43");
            case 7:
                return Color.parseColor("#FF5224");
            case 8:
                return Color.parseColor("#22BB43");
            default:
                return Color.parseColor("#999999");
        }
    }

    public static String Int2Payway(int i) {
        switch (i) {
            case 1:
                return "微信";
            case 2:
                return "支付宝二维码";
            case 3:
                return "银行卡";
            case 4:
                return "支付宝账号";
            case 5:
                return "花呗";
            case 6:
                return "信用卡";
            case 7:
                return "云闪付";
            default:
                return "未选择";
        }
    }

    public static int Int2PaywayTextColor(int i) {
        switch (i) {
            case 1:
                return Color.parseColor("#333333");
            case 2:
                return Color.parseColor("#333333");
            case 3:
                return Color.parseColor("#333333");
            case 4:
                return Color.parseColor("#333333");
            case 5:
                return Color.parseColor("#333333");
            case 6:
                return Color.parseColor("#333333");
            case 7:
                return Color.parseColor("#333333");
            default:
                return Color.parseColor("#999999");
        }
    }

    public static String Time2TimeFTimeZone(String str) {
        Date stringToDate = stringToDate(str, "yyyy-MM-dd HH:mm:ss");
        if (stringToDate == null) {
            return "";
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        stringToDate.setTime((stringToDate.getTime() + TimeZone.getDefault().getRawOffset()) - 28800000);
        return simpleDateFormat.format(stringToDate);
    }

    public static long checkRemainingTine(String str, String str2, int i) {
        Date stringToDate = stringToDate(str, "yyyy-MM-dd HH:mm:ss");
        if (stringToDate == null) {
            return 0L;
        }
        Date date = new Date();
        date.setTime(((stringToDate.getTime() + ((i * 60) * 1000)) + TimeZone.getDefault().getRawOffset()) - 28800000);
        Date stringToDate2 = stringToDate(str2, "yyyy-MM-dd HH:mm:ss");
        stringToDate2.setTime((stringToDate2.getTime() + TimeZone.getDefault().getRawOffset()) - 28800000);
        if (stringToDate2.getTime() > date.getTime()) {
            return 0L;
        }
        return date.getTime() - stringToDate2.getTime();
    }

    public static String formatDate(Date date, String str) {
        return date == null ? "" : new SimpleDateFormat(str).format(date);
    }

    public static int getGrayColor() {
        return Color.parseColor("#cccccc");
    }

    public static JCUIInterface getInstance() {
        if (instance == null) {
            instance = new JCUIInterface();
        }
        return instance;
    }

    public static JCPayTypeData getPayTypeByPayWayName(String str) {
        if (payWayMap == null) {
            HashMap hashMap = new HashMap();
            payWayMap = hashMap;
            hashMap.put("微信", new JCPayTypeData(1, C1528R.C1530drawable.ui_grid_paytype_wechat, "微信", C1528R.C1530drawable.ui_chatitem_paytype_wechat, false, C1528R.C1530drawable.ui_scroll_paytype_wechat, Color.parseColor("#4EC969")));
            payWayMap.put("支付宝二维码", new JCPayTypeData(2, C1528R.C1530drawable.ui_grid_paytype_aliayewm, "支付宝二维码", C1528R.C1530drawable.ui_chatitem_paytype_aliayewm, false, C1528R.C1530drawable.ui_scroll_paytype_alipayewm, Color.parseColor("#3CB4F9")));
            payWayMap.put("银行卡", new JCPayTypeData(3, C1528R.C1530drawable.ui_grid_paytype_bankcard, "银行卡", C1528R.C1530drawable.ui_chatitem_paytype_bankcard, true, C1528R.C1530drawable.ui_scroll_paytype_bankcard, Color.parseColor("#FFB45A")));
            payWayMap.put("支付宝账号", new JCPayTypeData(4, C1528R.C1530drawable.ui_grid_paytype_aliayaccount, "支付宝账号", C1528R.C1530drawable.ui_chatitem_paytype_aliayaccount, true, C1528R.C1530drawable.ui_scroll_paytype_alipayaccount, Color.parseColor("#3CB4F9")));
            payWayMap.put("花呗", new JCPayTypeData(5, C1528R.C1530drawable.ui_grid_paytype_huabei, "花呗", C1528R.C1530drawable.ui_chatitem_paytype_huabei, false, C1528R.C1530drawable.ui_scroll_paytype_huabei, Color.parseColor("#3CB4F9")));
            payWayMap.put("信用卡", new JCPayTypeData(6, C1528R.C1530drawable.ui_grid_paytype_creditcard, "信用卡", C1528R.C1530drawable.ui_chatitem_paytype_creditcard, false, C1528R.C1530drawable.ui_scroll_paytype_creditcard, Color.parseColor("#F6875C")));
            payWayMap.put("云闪付", new JCPayTypeData(7, C1528R.C1530drawable.ui_grid_paytype_quickcloud, "云闪付", C1528R.C1530drawable.ui_chatitem_paytype_quickcloud, true, C1528R.C1530drawable.ui_scroll_paytype_quickclound, Color.parseColor("#EF5959")));
        }
        JCPayTypeData jCPayTypeData = payWayMap.get(str);
        return jCPayTypeData == null ? new JCPayTypeData(0, C1528R.C1530drawable.ui_grid_paytype_wechat, "未知", C1528R.C1530drawable.ui_chatitem_paytype_wechat, false, C1528R.C1530drawable.ui_scroll_paytype_wechat, Color.parseColor("#4EC969")) : jCPayTypeData;
    }

    public static int getPriceColor() {
        return Color.parseColor("#ff5224");
    }

    public static SimpleDateFormat getSimpleDateFormatDATE() {
        if (sdfyyyyMMdd == null) {
            sdfyyyyMMdd = new SimpleDateFormat("yyyy.MM.dd");
        }
        return sdfyyyyMMdd;
    }

    public static SimpleDateFormat getSimpleDateFormatHHmm() {
        if (sdfHHmm == null) {
            sdfHHmm = new SimpleDateFormat("HH:mm");
        }
        return sdfHHmm;
    }

    public static SimpleDateFormat getSimpleDateFormatLONG() {
        if (sdfLong == null) {
            sdfLong = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        }
        return sdfLong;
    }

    public static SimpleDateFormat getSimpleDateFormatMMdd() {
        if (sdfMMdd == null) {
            sdfMMdd = new SimpleDateFormat(TIME_FORMAT_MMdd);
        }
        return sdfMMdd;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001a, code lost:
        if (r2 != 0) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String second2Time(long r10) {
        /*
            r0 = 3600(0xe10, double:1.7786E-320)
            long r2 = r10 % r0
            r4 = 60
            r6 = 0
            int r8 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r8 <= 0) goto L21
            long r10 = r10 / r0
            int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r0 == 0) goto L1f
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L1d
            long r0 = r2 / r4
            long r2 = r2 % r4
            int r4 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r4 == 0) goto L2c
            goto L2d
        L1d:
            r0 = r6
            goto L2d
        L1f:
            r0 = r6
            goto L2c
        L21:
            long r0 = r10 / r4
            long r2 = r10 % r4
            int r10 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r10 == 0) goto L2b
            r10 = r6
            goto L2d
        L2b:
            r10 = r6
        L2c:
            r2 = r6
        L2d:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "0"
            r6 = 9
            java.lang.String r8 = ""
            int r9 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r9 <= 0) goto L3e
            r9 = r8
            goto L3f
        L3e:
            r9 = r5
        L3f:
            r4.append(r9)
            r4.append(r10)
            java.lang.String r10 = ":"
            r4.append(r10)
            int r11 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r11 <= 0) goto L50
            r11 = r8
            goto L51
        L50:
            r11 = r5
        L51:
            r4.append(r11)
            r4.append(r0)
            r4.append(r10)
            int r10 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r10 <= 0) goto L5f
            r5 = r8
        L5f:
            r4.append(r5)
            r4.append(r2)
            r4.append(r8)
            java.lang.String r10 = r4.toString()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: co.tinode.tindroid.JCUIInterface.second2Time(long):java.lang.String");
    }

    public static String shortDate(Date date) {
        return date == null ? "null date" : getSimpleDateFormatHHmm().format(Long.valueOf(date.getTime()));
    }

    public static Date stringToDate(String str, String str2) {
        try {
            return new SimpleDateFormat(str2).parse(str);
        } catch (ParseException e) {
            e.printStackTrace();
            return null;
        }
    }

    public Bitmap createQRImage(String str, int i, int i2) {
        if (str != null) {
            try {
                if (!"".equals(str) && str.length() >= 1) {
                    Hashtable hashtable = new Hashtable();
                    hashtable.put(EncodeHintType.CHARACTER_SET, "utf-8");
                    hashtable.put(EncodeHintType.MARGIN, 1);
                    C7061b a = new C7206b().mo46070a(str, BarcodeFormat.QR_CODE, i, i2, hashtable);
                    int[] iArr = new int[i * i2];
                    for (int i3 = 0; i3 < i2; i3++) {
                        for (int i4 = 0; i4 < i; i4++) {
                            if (a.m46793a(i4, i3)) {
                                iArr[(i3 * i) + i4] = -16777216;
                            } else {
                                iArr[(i3 * i) + i4] = -1;
                            }
                        }
                    }
                    Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                    createBitmap.setPixels(iArr, 0, i, 0, 0, i, i2);
                    return createBitmap;
                }
            } catch (WriterException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public List<Topic> getJCAgentConcersation() {
        return Cache.getTinode().getTopicMyAgent();
    }

    public int getJCUnreadOrder() {
        if (JCCoreInterface.getOrderViewMax() <= 0) {
            return JCCoreInterface.getInstance().getUnreadAllOrder();
        }
        int i = 0;
        for (JCMyOrderData jCMyOrderData : getOrderList()) {
            JCCoreInterface jCCoreInterface = JCCoreInterface.getInstance();
            i += jCCoreInterface.getUnreadOrder(Tinode.TOPIC_USR_PREFIX + jCMyOrderData.getAgentTinodeIdEncode(), jCMyOrderData.getId());
        }
        return i;
    }

    public Topic getJcAgentTopic(String str) {
        return Cache.getTinode().getJcAgentTopic(str);
    }

    public JCMyOrderData getJcMyOrderData() {
        return this.jcMyOrderData;
    }

    public String getMallHomeTitle() {
        return this.mallHomeTitle;
    }

    public String getOrderCode() {
        return this.orderCode;
    }

    public List<JCMyOrderData> getOrderList() {
        if (this.orderList == null) {
            this.orderList = new ArrayList();
        }
        return this.orderList;
    }

    public String getOrderListTitle() {
        return this.orderListTitle;
    }

    public long getPriceByCount(long j, List<JCSkuPrice> list) {
        long price;
        if (list == null || list.size() < 1) {
            return 0L;
        }
        int i = 0;
        while (true) {
            if (i >= list.size()) {
                price = list.get(list.size() - 1).getPrice();
                break;
            }
            JCSkuPrice jCSkuPrice = list.get(i);
            if (j >= jCSkuPrice.getMin() && j < jCSkuPrice.getMax()) {
                price = jCSkuPrice.getPrice();
                break;
            }
            i++;
        }
        return price * j;
    }

    public boolean isHasCreateOrder() {
        return this.hasCreateOrder;
    }

    public void jcAgentChat(final Activity activity, String str, String str2, final JcOperateListener jcOperateListener) {
        if (getInstance().getJcAgentTopic(str) == null) {
            final TopicData agentChatData = TopicData.getAgentChatData(str, str2);
            Cache.getTinode();
            Tinode.newTopicTmp(agentChatData, null).subscribeNoGetData().thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tindroid.JCUIInterface.7
                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                    Log.e("临时会话", "订阅成功" + agentChatData.topicType);
                    Activity activity2 = activity;
                    if (activity2 == null || activity2.isFinishing() || activity.isDestroyed()) {
                        JcOperateListener jcOperateListener2 = jcOperateListener;
                        if (jcOperateListener2 != null) {
                            jcOperateListener2.onJcError(400, "订阅失败");
                        }
                        return null;
                    }
                    activity.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.JCUIInterface.7.1
                        @Override // java.lang.Runnable
                        public void run() {
                            C12217 r0 = C12217.this;
                            JCUIInterface.this.waitingMeta(activity, agentChatData, jcOperateListener);
                        }
                    });
                    return null;
                }
            }, new PromisedReply.FailureListener<ServerMessage>() { // from class: co.tinode.tindroid.JCUIInterface.8
                @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
                public <E extends Exception> PromisedReply<ServerMessage> onFailure(E e) {
                    Log.e("临时会话", "订阅失败");
                    JcOperateListener jcOperateListener2 = jcOperateListener;
                    if (jcOperateListener2 == null) {
                        return null;
                    }
                    jcOperateListener2.onJcError(400, "订阅失败");
                    return null;
                }
            });
            return;
        }
        Intent intent = new Intent(activity, MessageAgentActivity.class);
        intent.putExtra("topic", str);
        activity.startActivity(intent);
        if (jcOperateListener != null) {
            jcOperateListener.onJcSuccess(200, "成功");
        }
    }

    public int jcAgentConversation(Activity activity) {
        if (!JCCoreInterface.getInstance().isJCUIHttpLogin()) {
            JCCoreApplication.showJcToast(!NetUtil.isNetConnect() ? "操作失败，网络或服务器异常" : "抱歉，网络异常或未登录！");
            return -1;
        }
        activity.startActivity(new Intent(activity, MyAgentConversationActivity.class));
        return 1;
    }

    public void jcAgentList(Activity activity, String str, String str2, String str3, String str4, String str5, int i, String str6, String str7, int i2, int i3) {
        Intent intent = new Intent(activity, MyAgentListActivity.class);
        intent.putExtra("appFlag", str);
        intent.putExtra("appKey", str2);
        intent.putExtra("appSecret", str3);
        intent.putExtra("appUserId", str4);
        intent.putExtra("name", str5);
        intent.putExtra("level", i);
        intent.putExtra("logo", str6);
        intent.putExtra("nickname", str7);
        intent.putExtra("onlineStatus", i2);
        intent.putExtra("workStatus", i3);
        activity.startActivity(intent);
    }

    public void jcBillAdd(long j, int i, String str, String str2, String str3, long j2, String str4, String str5, HashMap<String, Object> hashMap, RequestCallback requestCallback) {
        JCCoreHttpInterface.getInstance().billAdd(j, i, str, str2, str3, j2, str4, str5, hashMap, requestCallback);
    }

    public void jcBillList(long j, int i, int i2, RequestCallback requestCallback) {
        JCCoreHttpInterface.getInstance().billList(j, i, i2, requestCallback);
    }

    public void jcCurrencyList(RequestCallback requestCallback) {
        JCCoreHttpInterface.getInstance().currencyList(requestCallback);
    }

    public void jcCurrencySimple(RequestCallback requestCallback) {
        JCCoreHttpInterface.getInstance().currencySimple(requestCallback);
    }

    public void jcCurrencyVirtual(RequestCallback requestCallback) {
        JCCoreHttpInterface.getInstance().currencyVirtual(requestCallback);
    }

    public void jcLogoList(RequestCallback requestCallback) {
        JCCoreHttpInterface.getInstance().logoList(requestCallback);
    }

    public void jcOrderAdd(String str, long j, long j2, RequestCallback requestCallback) {
        JCCoreHttpInterface.getInstance().orderAdd(str, j, j2, requestCallback);
    }

    public void jcOrderAddSimple(final Activity activity, String str, long j, final int i, final JCOrderAddSimpleCallBack jCOrderAddSimpleCallBack) {
        if (!JCCoreInterface.getInstance().isJCUIHttpLogin()) {
            JCCoreApplication.showJcToast(!NetUtil.isNetConnect() ? "操作失败，网络或服务器异常" : "抱歉，网络异常或未登录！");
            if (jCOrderAddSimpleCallBack != null) {
                jCOrderAddSimpleCallBack.error(-1, "异常");
            }
        } else if (i < 1) {
            if (jCOrderAddSimpleCallBack != null) {
                jCOrderAddSimpleCallBack.error(-1, "购买数量必须大于0");
            }
        } else if (j > 0) {
            orderAdd(activity, str, j, i, jCOrderAddSimpleCallBack);
        } else {
            JCCoreHttpInterface.getInstance().skuGet(str, new RequestCallback() { // from class: co.tinode.tindroid.JCUIInterface.2
                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onFailure(int i2, String str2, ResponseBean responseBean) {
                    JCCoreApplication.showJcToast(str2);
                    JCOrderAddSimpleCallBack jCOrderAddSimpleCallBack2 = jCOrderAddSimpleCallBack;
                    if (jCOrderAddSimpleCallBack2 != null) {
                        jCOrderAddSimpleCallBack2.error(i2, str2);
                    }
                }

                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onSuccess(ResponseBean responseBean) {
                    Activity activity2 = activity;
                    if (activity2 == null || activity2.isFinishing() || activity.isDestroyed()) {
                        JCOrderAddSimpleCallBack jCOrderAddSimpleCallBack2 = jCOrderAddSimpleCallBack;
                        if (jCOrderAddSimpleCallBack2 != null) {
                            jCOrderAddSimpleCallBack2.error(-1, "异常");
                            return;
                        }
                        return;
                    }
                    JCMallData jCMallData = (JCMallData) new Gson().fromJson(responseBean.getData(), new TypeToken<JCMallData>() { // from class: co.tinode.tindroid.JCUIInterface.2.1
                    }.getType());
                    if (jCMallData == null) {
                        JCOrderAddSimpleCallBack jCOrderAddSimpleCallBack3 = jCOrderAddSimpleCallBack;
                        if (jCOrderAddSimpleCallBack3 != null) {
                            jCOrderAddSimpleCallBack3.error(-1, "异常");
                        }
                    } else if (jCMallData.getOnlyOne() == 1) {
                        if (i != 1) {
                            JCOrderAddSimpleCallBack jCOrderAddSimpleCallBack4 = jCOrderAddSimpleCallBack;
                            if (jCOrderAddSimpleCallBack4 != null) {
                                jCOrderAddSimpleCallBack4.error(-1, "该商品一次只能购买1");
                                return;
                            }
                            return;
                        }
                        JCUIInterface.this.orderAdd(activity, jCMallData.getId(), jCMallData.getMoney(), 1, jCOrderAddSimpleCallBack);
                    } else if (jCMallData.getFixed() == 1) {
                        JCUIInterface.this.orderAdd(activity, jCMallData.getId(), jCMallData.getMoney() * i, i, jCOrderAddSimpleCallBack);
                    } else {
                        JCUIInterface.this.orderAdd(activity, jCMallData.getId(), JCUIInterface.getInstance().getPriceByCount(i, jCMallData.getList()), i, jCOrderAddSimpleCallBack);
                    }
                }
            });
        }
    }

    public void jcOrderAddSimple(Activity activity, String str, long j, JCOrderAddSimpleCallBack jCOrderAddSimpleCallBack) {
        jcOrderAddSimple(activity, str, j, 1, jCOrderAddSimpleCallBack);
    }

    public void jcOrderCancel(String str, int i, RequestCallback requestCallback) {
        JCCoreHttpInterface.getInstance().orderCancel(str, i, requestCallback);
    }

    public void jcOrderCancelQueue(RequestCallback requestCallback) {
        JCCoreHttpInterface.getInstance().orderCancelQueue(requestCallback);
    }

    public void jcOrderGet(String str, RequestCallback requestCallback) {
        JCCoreHttpInterface.getInstance().orderGet(str, requestCallback);
    }

    public void jcOrderList(int i, int i2, String str, RequestCallback requestCallback) {
        JCCoreHttpInterface.getInstance().orderList(i, i2, str, requestCallback);
    }

    public void jcOrderUpdate(String str, int i, RequestCallback requestCallback) {
        JCCoreHttpInterface.getInstance().orderUpdate(str, i, requestCallback);
    }

    public void jcPayBenefit(String str, RequestCallback requestCallback) {
        JCCoreHttpInterface.getInstance().payBenefit(str, requestCallback);
    }

    public void jcRequestAgentList(String str, String str2, String str3, String str4, String str5, int i, String str6, String str7, int i2, int i3, RequestCallback requestCallback) {
        JCCoreHttpInterface.getInstance().agentList(str, str2, str3, str4, str5, i, str6, str7, i2, i3, requestCallback);
    }

    public void jcRequestPayBenefit(String str, RequestCallback requestCallback) {
        JCCoreHttpInterface.getInstance().payBenefitFast(str, requestCallback);
    }

    public void jcSetPassword(String str, RequestCallback requestCallback) {
        JCCoreHttpInterface.getInstance().setPassword(str, requestCallback);
    }

    public void jcSkuList(RequestCallback requestCallback) {
        JCCoreHttpInterface.getInstance().skuList(requestCallback);
    }

    public void jcUpdatePassword(String str, String str2, RequestCallback requestCallback) {
        JCCoreHttpInterface.getInstance().businessPassword(str, str2, requestCallback);
    }

    public void jcVisualAgent(String str, String str2, String str3, String str4, int i, String str5, String str6, int i2, int i3, RequestCallback requestCallback) {
        JCCoreHttpInterface.getInstance().visualAgent(str, str2, str3, str4, i, str5, str6, i2, i3, requestCallback);
    }

    public void jcWalletInfo(RequestCallback requestCallback) {
        JCCoreHttpInterface.getInstance().walletInfo(requestCallback);
    }

    public void loadOrders() {
        if (JCCoreInterface.getOrderViewMax() >= 1) {
            JCCoreHttpInterface jCCoreHttpInterface = JCCoreHttpInterface.getInstance();
            int i = 500;
            if (JCCoreInterface.getOrderViewMax() <= 500) {
                i = JCCoreInterface.getOrderViewMax();
            }
            jCCoreHttpInterface.orderList(1, i, new RequestCallback() { // from class: co.tinode.tindroid.JCUIInterface.4
                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onFailure(int i2, String str, ResponseBean responseBean) {
                }

                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onSuccess(ResponseBean responseBean) {
                    JCUIInterface.this.orderList = (List) new Gson().fromJson(responseBean.getData(), new TypeToken<List<JCMyOrderData>>() { // from class: co.tinode.tindroid.JCUIInterface.4.1
                    }.getType());
                }
            });
        }
    }

    public void orderAdd(final Activity activity, String str, long j, int i, final JCOrderAddSimpleCallBack jCOrderAddSimpleCallBack) {
        if (!JCCoreInterface.getInstance().isJCUIHttpLogin()) {
            JCCoreApplication.showJcToast(!NetUtil.isNetConnect() ? "操作失败，网络或服务器异常" : "抱歉，网络异常或未登录！");
            if (jCOrderAddSimpleCallBack != null) {
                jCOrderAddSimpleCallBack.error(-1, "异常");
                return;
            }
            return;
        }
        JCCoreHttpInterface.getInstance().orderAdd(str, j, i, new RequestCallback() { // from class: co.tinode.tindroid.JCUIInterface.3
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i2, String str2, ResponseBean responseBean) {
                JCOrderAddSimpleCallBack jCOrderAddSimpleCallBack2 = jCOrderAddSimpleCallBack;
                if (jCOrderAddSimpleCallBack2 != null) {
                    jCOrderAddSimpleCallBack2.error(i2, str2);
                }
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                Activity activity2 = activity;
                if (activity2 == null || activity2.isFinishing() || activity.isDestroyed()) {
                    JCOrderAddSimpleCallBack jCOrderAddSimpleCallBack2 = jCOrderAddSimpleCallBack;
                    if (jCOrderAddSimpleCallBack2 != null) {
                        jCOrderAddSimpleCallBack2.error(-1, "异常");
                        return;
                    }
                    return;
                }
                final JCMyOrderData jCMyOrderData = (JCMyOrderData) new Gson().fromJson(responseBean.getData(), new TypeToken<JCMyOrderData>() { // from class: co.tinode.tindroid.JCUIInterface.3.1
                }.getType());
                if (jCMyOrderData.getResultStatus() == 0) {
                    JCUIInterface.getInstance().stopJCWait();
                    JCUIInterface.getInstance().startJCMsgActivity(activity, jCMyOrderData.getAgentTinodeIdEncode(), jCMyOrderData.getId(), jCMyOrderData.getOrderType());
                } else if (jCMyOrderData.getResultStatus() == 1 || jCMyOrderData.getResultStatus() == 3) {
                    JCUIInterface.getInstance().startJCWaitActivity(activity, jCMyOrderData, true);
                } else if (jCMyOrderData.getResultStatus() == 2) {
                    DialogUtil.showHasOrderDialog(activity, jCMyOrderData.getSkuName(), jCMyOrderData.getAmount(), new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.JCUIInterface.3.2
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i2) {
                            JCUIInterface.getInstance().stopJCWait();
                            JCUIInterface.getInstance().startJCMsgActivity(activity, jCMyOrderData.getAgentTinodeIdEncode(), jCMyOrderData.getId(), jCMyOrderData.getOrderType());
                        }
                    });
                } else if (jCMyOrderData.getResultStatus() == 4) {
                    Log.e(JCUIInterface.TAG, "下单失败，请勿在不同设备同时下单！");
                    JCCoreApplication.showJcToast("下单失败，请勿在不同设备同时下单！");
                } else {
                    JCCoreApplication.showJcToast(jCMyOrderData.getResultStatus() == 5 ? "抱歉，当前没有代理值班" : "网络异常");
                }
                JCOrderAddSimpleCallBack jCOrderAddSimpleCallBack3 = jCOrderAddSimpleCallBack;
                if (jCOrderAddSimpleCallBack3 != null) {
                    jCOrderAddSimpleCallBack3.success(new HashMap<>());
                }
            }
        });
    }

    public Drafty parseDrafty4JCCancleOrder(String str, int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("msgType", 4);
        hashMap.put("orderId", str);
        Drafty parseOrder = Drafty.parseOrder(str, i, new Gson().toJson(hashMap));
        parseOrder.setType(Integer.valueOf(i));
        return parseOrder;
    }

    public Drafty parseDrafty4JCMessageForLinkAgent(String str, int i, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("msgType", 9);
        hashMap.put(C16398a.f51310e, "已为您接入代理：" + str2);
        Drafty parseOrder = Drafty.parseOrder(str, i, new Gson().toJson(hashMap));
        parseOrder.setType(Integer.valueOf(i));
        return parseOrder;
    }

    public Drafty parseDrafty4JCMessageForUploadPlugin(String str, int i, Object obj, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("msgType", 8);
        if (obj != null) {
            hashMap.put("imageData", obj);
        }
        if (str2 != null) {
            hashMap.put("ref", str2);
        }
        Drafty parseOrder = Drafty.parseOrder(str, i, new Gson().toJson(hashMap));
        parseOrder.setType(Integer.valueOf(i));
        parseOrder.ent = null;
        parseOrder.fmt = null;
        return parseOrder;
    }

    public Drafty parseDrafty4JCMessageForUploadPluginFast(int i, Object obj, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("msgType", 8);
        if (obj != null) {
            hashMap.put("imageData", obj);
        }
        if (str != null) {
            hashMap.put("ref", str);
        }
        Drafty parseFast = Drafty.parseFast(new Gson().toJson(hashMap));
        parseFast.setType(Integer.valueOf(i));
        parseFast.ent = null;
        parseFast.fmt = null;
        return parseFast;
    }

    public Drafty parseDrafty4JCPayWayList(String str, int i, String str2, long j) {
        JCPayTypeData payTypeByPayWayName = getPayTypeByPayWayName(str2);
        HashMap hashMap = new HashMap();
        hashMap.put("msgType", 4);
        hashMap.put("PayWayId", Integer.valueOf(payTypeByPayWayName.getPayWayId()));
        hashMap.put("PayWayName", payTypeByPayWayName.getName());
        hashMap.put("IsCard", Boolean.valueOf(payTypeByPayWayName.isCard()));
        hashMap.put("Money", Long.valueOf(j));
        Drafty parseOrder = Drafty.parseOrder(str, i, new Gson().toJson(hashMap));
        parseOrder.setType(Integer.valueOf(i));
        return parseOrder;
    }

    public Drafty parseDrafty4JCPayWayListFast(String str) {
        JCPayTypeData payTypeByPayWayName = getPayTypeByPayWayName(str);
        HashMap hashMap = new HashMap();
        hashMap.put("msgType", 4);
        hashMap.put("PayWayId", Integer.valueOf(payTypeByPayWayName.getPayWayId()));
        hashMap.put("PayWayName", payTypeByPayWayName.getName());
        hashMap.put("IsCard", Boolean.valueOf(payTypeByPayWayName.isCard()));
        Drafty parseFast = Drafty.parseFast(new Gson().toJson(hashMap));
        parseFast.setType(17);
        return parseFast;
    }

    public Drafty parseDrafty4JCPayWaySelected(String str, int i, String str2, String str3) {
        JCPayTypeData payTypeByPayWayName = getPayTypeByPayWayName(str2);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("msgType", 4);
            jSONObject.put("PayWayName", payTypeByPayWayName.getName());
            if (!JCCoreHttpInterface.isNull(str3)) {
                jSONObject.put("payWayMessage", new JSONObject(str3));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        Drafty parseOrder = Drafty.parseOrder(str, i, jSONObject.toString());
        parseOrder.setType(Integer.valueOf(i));
        return parseOrder;
    }

    public Drafty parseDrafty4JCPayWaySelectedFast(int i, String str, String str2) {
        JCPayTypeData payTypeByPayWayName = getPayTypeByPayWayName(str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("msgType", 4);
            jSONObject.put("PayWayName", payTypeByPayWayName.getName());
            if (!JCCoreHttpInterface.isNull(str2)) {
                jSONObject.put("payWayMessage", new JSONObject(str2));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        Drafty parseFast = Drafty.parseFast(jSONObject.toString());
        parseFast.setType(Integer.valueOf(i));
        return parseFast;
    }

    public void richTextSub(SpannableString spannableString, String str, String str2, int i) {
        if (spannableString != null && str != null && str2 != null && str.contains(str2)) {
            int indexOf = str.indexOf(str2);
            spannableString.setSpan(new ForegroundColorSpan(i), indexOf, str2.length() + indexOf, 17);
        }
    }

    public void richTextSubFontSize(SpannableString spannableString, String str, String str2, float f) {
        if (spannableString != null && str != null && str2 != null && str.contains(str2)) {
            int indexOf = str.indexOf(str2);
            spannableString.setSpan(new RelativeSizeSpan(f), indexOf, str2.length() + indexOf, 17);
        }
    }

    public SpannableString richTextViewStar(String str, int i) {
        SpannableString spannableString = new SpannableString(str == null ? "" : str);
        richTextSub(spannableString, str, "*", i);
        return spannableString;
    }

    public void setHasCreateOrder(boolean z) {
        this.hasCreateOrder = z;
    }

    public void setJcMyOrderData(JCMyOrderData jCMyOrderData) {
        this.jcMyOrderData = jCMyOrderData;
    }

    public JCUIInterface setMallHomeTitle(String str) {
        this.mallHomeTitle = str;
        return this;
    }

    public JCUIInterface setOrderCode(String str) {
        this.orderCode = str;
        return this;
    }

    public void setOrderList(List<JCMyOrderData> list) {
        this.orderList = list;
    }

    public JCUIInterface setOrderListTitle(String str) {
        this.orderListTitle = str;
        return this;
    }

    public int startJCMsgActivity(final Activity activity, final String str, final String str2, final int i) {
        if (JCCoreInterface.getInstance().isJCUILogin()) {
            Tinode tinode = Cache.getTinode();
            tinode.getTopicOrder(Tinode.TOPIC_USR_PREFIX + str, str2);
            Intent intent = new Intent(activity, MessageActivity.class);
            intent.putExtra("topic", Tinode.TOPIC_USR_PREFIX + str);
            intent.putExtra("orderId", str2);
            intent.putExtra("orderType", i);
            intent.addFlags(C16398a.f51297ad);
            activity.startActivity(intent);
            return 1;
        } else if (!NetUtil.isNetConnect()) {
            JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
            return 0;
        } else if (JCCoreInterface.getInstance().isJCUIHttpLogin()) {
            JCCoreInterface.getInstance().jcReIMLogin(new JCCoreInterface.JCIMLoginListener() { // from class: co.tinode.tindroid.JCUIInterface.1
                @Override // co.tinode.tinodesdk.JCCoreInterface.JCIMLoginListener
                public void jcIMLoginError(int i2, String str3) {
                    JCCoreApplication.showJcToast("抱歉，网络链接失败！");
                }

                @Override // co.tinode.tinodesdk.JCCoreInterface.JCIMLoginListener
                public void jcIMLoginSuccess(HashMap<String, Object> hashMap) {
                    if (JCCoreApplication.getAppContext() != null) {
                        Tinode tinode2 = Cache.getTinode();
                        tinode2.getTopicOrder(Tinode.TOPIC_USR_PREFIX + str, str2);
                        Intent intent2 = new Intent(activity, MessageActivity.class);
                        intent2.putExtra("topic", Tinode.TOPIC_USR_PREFIX + str);
                        intent2.putExtra("orderId", str2);
                        intent2.putExtra("orderType", i);
                        intent2.addFlags(C16398a.f51297ad);
                        JCCoreApplication.getAppContext().startActivity(intent2);
                    }
                }
            });
            return 0;
        } else {
            activity.finish();
            return 0;
        }
    }

    public int startJCOderListActivity(Activity activity) {
        if (!JCCoreInterface.getInstance().isJCUIHttpLogin()) {
            JCCoreApplication.showJcToast(!NetUtil.isNetConnect() ? "操作失败，网络或服务器异常" : "抱歉，网络异常或未登录！");
            return -1;
        }
        Intent intent = new Intent(activity, OrderActivity.class);
        if (!JCCoreHttpInterface.isNull(this.orderCode)) {
            intent.putExtra("orderCode", this.orderCode);
        }
        if (!JCCoreHttpInterface.isNull(this.orderListTitle)) {
            intent.putExtra("title", this.orderListTitle);
        }
        activity.startActivity(intent);
        return 1;
    }

    public int startJCOderListActivity(Activity activity, String str, String str2) {
        if (!JCCoreInterface.getInstance().isJCUIHttpLogin()) {
            JCCoreApplication.showJcToast(!NetUtil.isNetConnect() ? "操作失败，网络或服务器异常" : "抱歉，网络异常或未登录！");
            return -1;
        }
        this.orderCode = str;
        this.orderListTitle = str2;
        Intent intent = new Intent(activity, OrderActivity.class);
        if (!JCCoreHttpInterface.isNull(str)) {
            intent.putExtra("orderCode", str);
        }
        if (!JCCoreHttpInterface.isNull(str2)) {
            intent.putExtra("title", str2);
        }
        activity.startActivity(intent);
        return 1;
    }

    public int startJCWaitActivity(Activity activity, JCMyOrderData jCMyOrderData, boolean z) {
        if (!JCCoreInterface.getInstance().isJCUIHttpLogin()) {
            JCCoreApplication.showJcToast(!NetUtil.isNetConnect() ? "操作失败，网络或服务器异常" : "抱歉，网络异常或未登录！");
            return -1;
        } else if (jCMyOrderData == null) {
            JCCoreApplication.showJcToast("数据不能为空！");
            return -1;
        } else {
            this.jcMyOrderData = jCMyOrderData;
            if (!z) {
                return 1;
            }
            activity.startActivity(new Intent(activity, WaitActivity.class));
            return 1;
        }
    }

    public int startJCWodeActivity(Activity activity) {
        if (!JCCoreInterface.getInstance().isJCUIHttpLogin()) {
            JCCoreApplication.showJcToast(!NetUtil.isNetConnect() ? "操作失败，网络或服务器异常" : "抱歉，网络异常或未登录！");
            return -1;
        }
        activity.startActivity(new Intent(activity, WalletActivity.class));
        return 1;
    }

    public int startUIActivity(Activity activity) {
        if (!JCCoreInterface.getInstance().isJCUIHttpLogin()) {
            JCCoreApplication.showJcToast(!NetUtil.isNetConnect() ? "操作失败，网络或服务器异常" : "抱歉，网络异常或未登录！");
            return -1;
        } else if (JCUITemplateUtil.getInstance().getTpl() == JCUITemplateUtil.TPL.DEFAULT) {
            activity.startActivity(new Intent(activity, MallActivity.class));
            return 1;
        } else if (JCUITemplateUtil.getInstance().getTpl() == JCUITemplateUtil.TPL.GRID) {
            return startUITemplate1Activity(activity);
        } else {
            if (JCUITemplateUtil.getInstance().getTpl() == JCUITemplateUtil.TPL.TAB) {
                return startUITemplate2Activity(activity);
            }
            if (JCUITemplateUtil.getInstance().getTpl() == JCUITemplateUtil.TPL.HORISCROLL) {
                return startUITemplate3Activity(activity);
            }
            return 1;
        }
    }

    public int startUITemplate1Activity(Activity activity) {
        if (!JCCoreInterface.getInstance().isJCUIHttpLogin()) {
            JCCoreApplication.showJcToast(!NetUtil.isNetConnect() ? "操作失败，网络或服务器异常" : "抱歉，网络异常或未登录！");
            return -1;
        }
        activity.startActivity(new Intent(activity, MallGridActivity.class));
        return 1;
    }

    public int startUITemplate2Activity(Activity activity) {
        if (!JCCoreInterface.getInstance().isJCUIHttpLogin()) {
            JCCoreApplication.showJcToast(!NetUtil.isNetConnect() ? "操作失败，网络或服务器异常" : "抱歉，网络异常或未登录！");
            return -1;
        }
        activity.startActivity(new Intent(activity, MallTabActivity.class));
        return 1;
    }

    public int startUITemplate3Activity(Activity activity) {
        if (!JCCoreInterface.getInstance().isJCUIHttpLogin()) {
            JCCoreApplication.showJcToast(!NetUtil.isNetConnect() ? "操作失败，网络或服务器异常" : "抱歉，网络异常或未登录！");
            return -1;
        }
        activity.startActivity(new Intent(activity, MallHoriScrollActivity.class));
        return 1;
    }

    public int startVirtualBankActivity(Activity activity) {
        if (!JCCoreInterface.getInstance().isJCUIHttpLogin()) {
            JCCoreApplication.showJcToast(!NetUtil.isNetConnect() ? "操作失败，网络或服务器异常" : "抱歉，网络异常或未登录！");
            return -1;
        }
        activity.startActivity(new Intent(activity, WalletActivity.class));
        return 1;
    }

    public boolean stopJCWait() {
        this.jcMyOrderData = null;
        return true;
    }

    public int typeId2MallBackgroundRes(int i) {
        if (this.malBackroundMap == null) {
            this.malBackroundMap = new HashMap<>();
        }
        if (!this.malBackroundMap.containsKey(Integer.valueOf(i))) {
            int[] iArr = mall_background_res;
            int length = iArr.length - 1;
            int i2 = iArr[length];
            if (i2 >= length) {
                i2 = 0;
            }
            this.malBackroundMap.put(Integer.valueOf(i), Integer.valueOf(mall_background_res[i2]));
            mall_background_res[length] = i2 + 1;
        }
        return this.malBackroundMap.get(Integer.valueOf(i)).intValue();
    }

    public void visualAdd(Activity activity, int i, String str, String str2, String str3, String str4, String str5, String str6, long j, RequestCallback requestCallback) {
        JCCoreHttpInterface.getInstance().visualAdd(i, str, str2, str3, str4, str5, str6, j, new C12186(requestCallback, activity, str, str2, str3, str4, str5, str6, j));
    }

    public void visualAdd(Activity activity, String str, String str2, String str3, String str4, String str5, String str6, long j, RequestCallback requestCallback) {
        JCCoreHttpInterface.getInstance().visualAdd(1, str, str2, str3, str4, str5, str6, j, new C12155(requestCallback, activity, str, str2, str3, str4, str5, str6, j));
    }

    public void waitingMeta(final Activity activity, final TopicData topicData, final JcOperateListener jcOperateListener) {
        CountDownTimer countDownTimer = this.openMessageListTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.openMessageListTimer = new CountDownTimer(10000L, 1000L) { // from class: co.tinode.tindroid.JCUIInterface.9
            @Override // android.os.CountDownTimer
            public void onFinish() {
                JcOperateListener jcOperateListener2;
                if (Cache.getTinode().getTopic(topicData) == null && (jcOperateListener2 = jcOperateListener) != null) {
                    jcOperateListener2.onJcError(400, "订阅失败");
                }
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j) {
                Topic topic = Cache.getTinode().getTopic(topicData);
                if (topic != null) {
                    Intent intent = new Intent(activity, MessageAgentActivity.class);
                    intent.putExtra("topic", topic.getName());
                    activity.startActivity(intent);
                    JcOperateListener jcOperateListener2 = jcOperateListener;
                    if (jcOperateListener2 != null) {
                        jcOperateListener2.onJcSuccess(200, "成功");
                    }
                    CountDownTimer countDownTimer2 = JCUIInterface.this.openMessageListTimer;
                    if (countDownTimer2 != null) {
                        countDownTimer2.cancel();
                        return;
                    }
                    return;
                }
                JcOperateListener jcOperateListener3 = jcOperateListener;
                if (jcOperateListener3 != null) {
                    jcOperateListener3.onJcError(400, "订阅失败");
                }
            }
        }.start();
    }
}
