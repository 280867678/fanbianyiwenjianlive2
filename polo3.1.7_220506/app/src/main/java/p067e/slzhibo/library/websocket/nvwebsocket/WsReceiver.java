package p067e.slzhibo.library.websocket.nvwebsocket;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.alibaba.fastjson.parser.JSONLexer;
import com.slzhibo.library.model.GiftItemEntity;
import com.slzhibo.library.model.SocketMessageEvent;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.qcloud.core.util.IOUtils;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: e.t.a.j.b.g */
/* loaded from: classes2.dex */
public class WsReceiver implements Handler.Callback {

    /* renamed from: b */
    public HandlerThread f20364b;

    /* renamed from: c */
    public Handler f20365c;

    /* renamed from: g */
    public WsManager f20369g;

    /* renamed from: d */
    public ConcurrentLinkedQueue<SocketMessageEvent> f20366d = new ConcurrentLinkedQueue<>();

    /* renamed from: e */
    public ConcurrentLinkedQueue<GiftItemEntity> f20367e = new ConcurrentLinkedQueue<>();

    /* renamed from: f */
    public ConcurrentLinkedQueue<GiftItemEntity> f20368f = new ConcurrentLinkedQueue<>();

    /* renamed from: h */
    public ConcurrentLinkedQueue<String> f20370h = new ConcurrentLinkedQueue<>();

    public WsReceiver(WsManager fVar) {
        this.f20369g = fVar;
    }

    /* renamed from: a */
    public void m996a(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f20370h.offer(str);
            m998a(2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: b */
    public final void m995b() {
        char c;
        SocketMessageEvent b = MessageHelper.m1064b(this.f20370h.poll());
        if (b != null) {
            String str = b.messageType;
            switch (str.hashCode()) {
                case -1981791680:
                    if (str.equals("msgBroadcast")) {
                        c = 31;
                        break;
                    }
                    c = 65535;
                    break;
                case -1758755289:
                    if (str.equals("lianmaiMatchTimeout")) {
                        c = '-';
                        break;
                    }
                    c = 65535;
                    break;
                case -1603387347:
                    if (str.equals("openNobilityBroadcast")) {
                        c = 27;
                        break;
                    }
                    c = 65535;
                    break;
                case -1598856750:
                    if (str.equals("banPostAll")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case -1483460454:
                    if (str.equals("convertPaidRoom")) {
                        c = '1';
                        break;
                    }
                    c = 65535;
                    break;
                case -1469736309:
                    if (str.equals("audioSeatChange")) {
                        c = 'B';
                        break;
                    }
                    c = 65535;
                    break;
                case -1330790228:
                    if (str.equals("intimateTaskAccept")) {
                        c = '5';
                        break;
                    }
                    c = 65535;
                    break;
                case -1302490523:
                    if (str.equals("consumeNotify")) {
                        c = 19;
                        break;
                    }
                    c = 65535;
                    break;
                case -1299831264:
                    if (str.equals("cancelInviting")) {
                        c = '%';
                        break;
                    }
                    c = 65535;
                    break;
                case -1268961704:
                    if (str.equals("intimateTaskCharge")) {
                        c = '7';
                        break;
                    }
                    c = 65535;
                    break;
                case -1256385881:
                    if (str.equals("tokenInvalidNotify")) {
                        c = 15;
                        break;
                    }
                    c = 65535;
                    break;
                case -1244355024:
                    if (str.equals("lianmaiEnd")) {
                        c = ')';
                        break;
                    }
                    c = 65535;
                    break;
                case -1242004544:
                    if (str.equals("chatReceipt")) {
                        c = ' ';
                        break;
                    }
                    c = 65535;
                    break;
                case -1088127726:
                    if (str.equals("audioDisconnect")) {
                        c = '<';
                        break;
                    }
                    c = 65535;
                    break;
                case -1052404422:
                    if (str.equals("updatePaidRoomPullStreamUrl")) {
                        c = '2';
                        break;
                    }
                    c = 65535;
                    break;
                case -1039689911:
                    if (str.equals("notify")) {
                        c = '\f';
                        break;
                    }
                    c = 65535;
                    break;
                case -1033917736:
                    if (str.equals("lianmaiSuccess")) {
                        c = '\'';
                        break;
                    }
                    c = 65535;
                    break;
                case -1000581427:
                    if (str.equals("audioSeatStatus")) {
                        c = 'E';
                        break;
                    }
                    c = 65535;
                    break;
                case -993690229:
                    if (str.equals("propSend")) {
                        c = JSONLexer.EOI;
                        break;
                    }
                    c = 65535;
                    break;
                case -992867598:
                    if (str.equals("grabGiftBoxBroadcast")) {
                        c = 25;
                        break;
                    }
                    c = 65535;
                    break;
                case -941691210:
                    if (str.equals("universalBroadcast")) {
                        c = 18;
                        break;
                    }
                    c = 65535;
                    break;
                case -939529900:
                    if (str.equals("userBluetoothDetail")) {
                        c = 'O';
                        break;
                    }
                    c = 65535;
                    break;
                case -903340183:
                    if (str.equals("shield")) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                case -842142792:
                    if (str.equals("intimateTaskRefuse")) {
                        c = '6';
                        break;
                    }
                    c = 65535;
                    break;
                case -635004876:
                    if (str.equals("audioConnect")) {
                        c = ':';
                        break;
                    }
                    c = 65535;
                    break;
                case -634778976:
                    if (str.equals("forbidLive")) {
                        c = '\r';
                        break;
                    }
                    c = 65535;
                    break;
                case -633171513:
                    if (str.equals("audioEnterSeat")) {
                        c = 'D';
                        break;
                    }
                    c = 65535;
                    break;
                case -566357442:
                    if (str.equals("buyLiveTicket")) {
                        c = '!';
                        break;
                    }
                    c = 65535;
                    break;
                case -535278809:
                    if (str.equals("pkStart")) {
                        c = '&';
                        break;
                    }
                    c = 65535;
                    break;
                case -476274530:
                    if (str.equals("anchorBluetoothTask")) {
                        c = 'N';
                        break;
                    }
                    c = 65535;
                    break;
                case -370196576:
                    if (str.equals("generalFlutterScreen")) {
                        c = 29;
                        break;
                    }
                    c = 65535;
                    break;
                case -355282718:
                    if (str.equals("liveDrawFinished")) {
                        c = IOUtils.DIR_SEPARATOR_UNIX;
                        break;
                    }
                    c = 65535;
                    break;
                case -339185956:
                    if (str.equals("balance")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case -337843889:
                    if (str.equals("banPost")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case -236148015:
                    if (str.equals("liveControl")) {
                        c = 11;
                        break;
                    }
                    c = 65535;
                    break;
                case -234370210:
                    if (str.equals("audioCancelApply")) {
                        c = 'F';
                        break;
                    }
                    c = 65535;
                    break;
                case -148968596:
                    if (str.equals("turntableStatusUpdate")) {
                        c = 30;
                        break;
                    }
                    c = 65535;
                    break;
                case -98444021:
                    if (str.equals("buyShelfProduct")) {
                        c = 'L';
                        break;
                    }
                    c = 65535;
                    break;
                case -21216891:
                    if (str.equals("postInterval")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 3052376:
                    if (str.equals("chat")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 3172656:
                    if (str.equals("gift")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 3641990:
                    if (str.equals("warn")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 16548271:
                    if (str.equals("userPrivateMessage")) {
                        c = '0';
                        break;
                    }
                    c = 65535;
                    break;
                case 96667762:
                    if (str.equals("entry")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 98509126:
                    if (str.equals("goOut")) {
                        c = '\n';
                        break;
                    }
                    c = 65535;
                    break;
                case 99368259:
                    if (str.equals("liveAdminGoOut")) {
                        c = 21;
                        break;
                    }
                    c = 65535;
                    break;
                case 102846135:
                    if (str.equals(ConstantUtils.LEAVE_TYPE)) {
                        c = '\t';
                        break;
                    }
                    c = 65535;
                    break;
                case 106691808:
                    if (str.equals("pkEnd")) {
                        c = '+';
                        break;
                    }
                    c = 65535;
                    break;
                case 129232527:
                    if (str.equals("grabGiftBox")) {
                        c = 23;
                        break;
                    }
                    c = 65535;
                    break;
                case 132753966:
                    if (str.equals("firstKill")) {
                        c = '*';
                        break;
                    }
                    c = 65535;
                    break;
                case 154838451:
                    if (str.equals("endExplainProduct")) {
                        c = 'K';
                        break;
                    }
                    c = 65535;
                    break;
                case 188071978:
                    if (str.equals("audioPlay")) {
                        c = 'C';
                        break;
                    }
                    c = 65535;
                    break;
                case 317295308:
                    if (str.equals("userGrade")) {
                        c = 16;
                        break;
                    }
                    c = 65535;
                    break;
                case 395254178:
                    if (str.equals("nobilityTrumpetBroadcast")) {
                        c = 28;
                        break;
                    }
                    c = 65535;
                    break;
                case 441119852:
                    if (str.equals("putGiftBox")) {
                        c = 22;
                        break;
                    }
                    c = 65535;
                    break;
                case 441614241:
                    if (str.equals("intimateTaskShow")) {
                        c = '4';
                        break;
                    }
                    c = 65535;
                    break;
                case 443530333:
                    if (str.equals("audioConnectInvite")) {
                        c = '=';
                        break;
                    }
                    c = 65535;
                    break;
                case 487782924:
                    if (str.equals("liveAdminBanPost")) {
                        c = 20;
                        break;
                    }
                    c = 65535;
                    break;
                case 692415848:
                    if (str.equals("audioConnectRefuse")) {
                        c = '?';
                        break;
                    }
                    c = 65535;
                    break;
                case 692428113:
                    if (str.equals("lianmaiInviting")) {
                        c = '\"';
                        break;
                    }
                    c = 65535;
                    break;
                case 720694193:
                    if (str.equals("intimateTaskChargeComplete")) {
                        c = '9';
                        break;
                    }
                    c = 65535;
                    break;
                case 798249924:
                    if (str.equals("liveSetting")) {
                        c = 14;
                        break;
                    }
                    c = 65535;
                    break;
                case 805483582:
                    if (str.equals("intimateTaskStart")) {
                        c = '3';
                        break;
                    }
                    c = 65535;
                    break;
                case 842238472:
                    if (str.equals("hideShelf")) {
                        c = 'H';
                        break;
                    }
                    c = 65535;
                    break;
                case 1225787890:
                    if (str.equals("liveDrawStart")) {
                        c = '.';
                        break;
                    }
                    c = 65535;
                    break;
                case 1253899162:
                    if (str.equals("audioConnectApply")) {
                        c = '>';
                        break;
                    }
                    c = 65535;
                    break;
                case 1316826486:
                    if (str.equals("intimateTaskBidFailed")) {
                        c = '8';
                        break;
                    }
                    c = 65535;
                    break;
                case 1332305199:
                    if (str.equals("audioConnectSuccess")) {
                        c = ';';
                        break;
                    }
                    c = 65535;
                    break;
                case 1374344608:
                    if (str.equals("assistKing")) {
                        c = ',';
                        break;
                    }
                    c = 65535;
                    break;
                case 1453750945:
                    if (str.equals("updateGameRecommend")) {
                        c = 'G';
                        break;
                    }
                    c = 65535;
                    break;
                case 1536462846:
                    if (str.equals("audioQuiet")) {
                        c = '@';
                        break;
                    }
                    c = 65535;
                    break;
                case 1585377747:
                    if (str.equals("notifyFP")) {
                        c = '(';
                        break;
                    }
                    c = 65535;
                    break;
                case 1603829384:
                    if (str.equals("displayShelf")) {
                        c = 'I';
                        break;
                    }
                    c = 65535;
                    break;
                case 1614129402:
                    if (str.equals("startExplainProduct")) {
                        c = 'J';
                        break;
                    }
                    c = 65535;
                    break;
                case 1672224412:
                    if (str.equals("declineInviting")) {
                        c = '$';
                        break;
                    }
                    c = 65535;
                    break;
                case 1680327801:
                    if (str.equals("giftTrumpet")) {
                        c = 17;
                        break;
                    }
                    c = 65535;
                    break;
                case 1702862769:
                    if (str.equals("anchorBluetoothNotice")) {
                        c = 'M';
                        break;
                    }
                    c = 65535;
                    break;
                case 1982953673:
                    if (str.equals("lianmaiMatchSuccess")) {
                        c = '#';
                        break;
                    }
                    c = 65535;
                    break;
                case 2021199175:
                    if (str.equals("grabGiftBoxNotified")) {
                        c = 24;
                        break;
                    }
                    c = 65535;
                    break;
                case 2095840248:
                    if (str.equals("audioUserLike")) {
                        c = 'A';
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    this.f20366d.offer(b);
                    m998a(0);
                    break;
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case '\b':
                case '\t':
                case '\n':
                case 11:
                case '\f':
                case '\r':
                case 14:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case ' ':
                case '!':
                case '\"':
                case '#':
                case '$':
                case '%':
                case '&':
                case '\'':
                case '(':
                case ')':
                case '*':
                case '+':
                case ',':
                case '-':
                case '.':
                case '/':
                case '0':
                case '1':
                case '2':
                case '3':
                case '4':
                case '5':
                case '6':
                case '7':
                case '8':
                case '9':
                case ':':
                case ';':
                case '<':
                case '=':
                case '>':
                case '?':
                case '@':
                case 'A':
                case 'B':
                case 'C':
                case 'D':
                case 'E':
                case 'F':
                case 'G':
                case 'H':
                case 'I':
                case 'J':
                case 'K':
                case 'L':
                case 'M':
                case 'N':
                case 'O':
                    if (this.f20369g.m1030d() != null) {
                        this.f20369g.m1030d().mo1084a(b);
                        break;
                    }
                    break;
            }
        }
        ConcurrentLinkedQueue<String> concurrentLinkedQueue = this.f20370h;
        if (concurrentLinkedQueue != null && !concurrentLinkedQueue.isEmpty()) {
            m998a(2);
        }
    }

    /* renamed from: c */
    public void m993c() {
        m998a(0);
    }

    /* renamed from: d */
    public void m992d() {
        m998a(4);
    }

    /* renamed from: e */
    public void m991e() {
        HandlerThread handlerThread = this.f20364b;
        if (handlerThread == null || !handlerThread.isAlive()) {
            this.f20364b = new HandlerThread("receiveMsgHandler");
            this.f20364b.setPriority(4);
            this.f20364b.start();
            this.f20365c = new Handler(this.f20364b.getLooper(), this);
        }
    }

    /* renamed from: f */
    public void m990f() {
        Handler handler = this.f20365c;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        HandlerThread handlerThread = this.f20364b;
        if (handlerThread != null) {
            try {
                if (Build.VERSION.SDK_INT >= 18) {
                    handlerThread.quitSafely();
                } else {
                    handlerThread.quit();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        m999a();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        GiftItemEntity poll;
        GiftItemEntity giftItemEntity;
        int i = message.what;
        if (i == 0) {
            SocketMessageEvent poll2 = this.f20366d.poll();
            if (poll2 == null || this.f20369g.m1030d() == null) {
                return true;
            }
            this.f20369g.m1030d().mo1084a(poll2);
            return true;
        } else if (i == 2) {
            m995b();
            return true;
        } else if (i != 3) {
            if (i != 4 || !this.f20369g.m1024f()) {
                return true;
            }
            ConcurrentLinkedQueue<GiftItemEntity> concurrentLinkedQueue = this.f20368f;
            if (concurrentLinkedQueue == null || concurrentLinkedQueue.isEmpty()) {
                giftItemEntity = this.f20367e.poll();
            } else {
                giftItemEntity = null;
                m998a(3);
            }
            if (giftItemEntity == null) {
                return true;
            }
            this.f20369g.m1040a(false);
            if (this.f20369g.m1030d() == null) {
                return true;
            }
            this.f20369g.m1030d().mo1085a(giftItemEntity);
            return true;
        } else if (!this.f20369g.m1024f() || (poll = this.f20368f.poll()) == null) {
            return true;
        } else {
            this.f20369g.m1040a(false);
            if (this.f20369g.m1030d() == null) {
                return true;
            }
            this.f20369g.m1030d().mo1085a(poll);
            return true;
        }
    }

    /* renamed from: a */
    public final void m998a(int i) {
        HandlerThread handlerThread;
        Handler handler = this.f20365c;
        if (handler != null && !handler.hasMessages(i) && (handlerThread = this.f20364b) != null && handlerThread.isAlive()) {
            this.f20365c.sendEmptyMessage(i);
        }
    }

    /* renamed from: a */
    public void m997a(GiftItemEntity giftItemEntity) {
        ConcurrentLinkedQueue<GiftItemEntity> concurrentLinkedQueue = this.f20368f;
        if (concurrentLinkedQueue != null && giftItemEntity != null) {
            if (concurrentLinkedQueue.size() == 50) {
                this.f20368f.poll();
            }
            this.f20368f.offer(giftItemEntity);
            m998a(3);
        }
    }

    /* renamed from: b */
    public void m994b(GiftItemEntity giftItemEntity) {
        ConcurrentLinkedQueue<GiftItemEntity> concurrentLinkedQueue = this.f20367e;
        if (concurrentLinkedQueue != null && giftItemEntity != null) {
            if (concurrentLinkedQueue.size() == 50) {
                this.f20367e.poll();
            }
            this.f20367e.offer(giftItemEntity);
            m998a(4);
        }
    }

    /* renamed from: a */
    public void m999a() {
        this.f20370h.clear();
        this.f20368f.clear();
        this.f20367e.clear();
        this.f20366d.clear();
    }
}
