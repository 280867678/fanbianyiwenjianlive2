package e.t.a.j.b;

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

/* compiled from: WsReceiver.java */
/* loaded from: classes2.dex */
public class g implements Handler.Callback {

    /* renamed from: b  reason: collision with root package name */
    public HandlerThread f14103b;

    /* renamed from: c  reason: collision with root package name */
    public Handler f14104c;

    /* renamed from: g  reason: collision with root package name */
    public f f14108g;

    /* renamed from: d  reason: collision with root package name */
    public ConcurrentLinkedQueue<SocketMessageEvent> f14105d = new ConcurrentLinkedQueue<>();

    /* renamed from: e  reason: collision with root package name */
    public ConcurrentLinkedQueue<GiftItemEntity> f14106e = new ConcurrentLinkedQueue<>();

    /* renamed from: f  reason: collision with root package name */
    public ConcurrentLinkedQueue<GiftItemEntity> f14107f = new ConcurrentLinkedQueue<>();

    /* renamed from: h  reason: collision with root package name */
    public ConcurrentLinkedQueue<String> f14109h = new ConcurrentLinkedQueue<>();

    public g(f fVar) {
        this.f14108g = fVar;
    }

    public void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f14109h.offer(str);
            a(2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void b() {
        char c2;
        SocketMessageEvent b2 = e.b(this.f14109h.poll());
        if (b2 != null) {
            String str = b2.messageType;
            switch (str.hashCode()) {
                case -1981791680:
                    if (str.equals("msgBroadcast")) {
                        c2 = 31;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1758755289:
                    if (str.equals("lianmaiMatchTimeout")) {
                        c2 = '-';
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1603387347:
                    if (str.equals("openNobilityBroadcast")) {
                        c2 = 27;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1598856750:
                    if (str.equals("banPostAll")) {
                        c2 = 6;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1483460454:
                    if (str.equals("convertPaidRoom")) {
                        c2 = '1';
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1469736309:
                    if (str.equals("audioSeatChange")) {
                        c2 = 'B';
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1330790228:
                    if (str.equals("intimateTaskAccept")) {
                        c2 = '5';
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1302490523:
                    if (str.equals("consumeNotify")) {
                        c2 = 19;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1299831264:
                    if (str.equals("cancelInviting")) {
                        c2 = '%';
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1268961704:
                    if (str.equals("intimateTaskCharge")) {
                        c2 = '7';
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1256385881:
                    if (str.equals("tokenInvalidNotify")) {
                        c2 = 15;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1244355024:
                    if (str.equals("lianmaiEnd")) {
                        c2 = ')';
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1242004544:
                    if (str.equals("chatReceipt")) {
                        c2 = ' ';
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1088127726:
                    if (str.equals("audioDisconnect")) {
                        c2 = '<';
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1052404422:
                    if (str.equals("updatePaidRoomPullStreamUrl")) {
                        c2 = '2';
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1039689911:
                    if (str.equals("notify")) {
                        c2 = '\f';
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1033917736:
                    if (str.equals("lianmaiSuccess")) {
                        c2 = '\'';
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1000581427:
                    if (str.equals("audioSeatStatus")) {
                        c2 = 'E';
                        break;
                    }
                    c2 = 65535;
                    break;
                case -993690229:
                    if (str.equals("propSend")) {
                        c2 = JSONLexer.EOI;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -992867598:
                    if (str.equals("grabGiftBoxBroadcast")) {
                        c2 = 25;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -941691210:
                    if (str.equals("universalBroadcast")) {
                        c2 = 18;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -939529900:
                    if (str.equals("userBluetoothDetail")) {
                        c2 = 'O';
                        break;
                    }
                    c2 = 65535;
                    break;
                case -903340183:
                    if (str.equals("shield")) {
                        c2 = '\b';
                        break;
                    }
                    c2 = 65535;
                    break;
                case -842142792:
                    if (str.equals("intimateTaskRefuse")) {
                        c2 = '6';
                        break;
                    }
                    c2 = 65535;
                    break;
                case -635004876:
                    if (str.equals("audioConnect")) {
                        c2 = ':';
                        break;
                    }
                    c2 = 65535;
                    break;
                case -634778976:
                    if (str.equals("forbidLive")) {
                        c2 = '\r';
                        break;
                    }
                    c2 = 65535;
                    break;
                case -633171513:
                    if (str.equals("audioEnterSeat")) {
                        c2 = 'D';
                        break;
                    }
                    c2 = 65535;
                    break;
                case -566357442:
                    if (str.equals("buyLiveTicket")) {
                        c2 = '!';
                        break;
                    }
                    c2 = 65535;
                    break;
                case -535278809:
                    if (str.equals("pkStart")) {
                        c2 = '&';
                        break;
                    }
                    c2 = 65535;
                    break;
                case -476274530:
                    if (str.equals("anchorBluetoothTask")) {
                        c2 = 'N';
                        break;
                    }
                    c2 = 65535;
                    break;
                case -370196576:
                    if (str.equals("generalFlutterScreen")) {
                        c2 = 29;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -355282718:
                    if (str.equals("liveDrawFinished")) {
                        c2 = IOUtils.DIR_SEPARATOR_UNIX;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -339185956:
                    if (str.equals("balance")) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -337843889:
                    if (str.equals("banPost")) {
                        c2 = 5;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -236148015:
                    if (str.equals("liveControl")) {
                        c2 = 11;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -234370210:
                    if (str.equals("audioCancelApply")) {
                        c2 = 'F';
                        break;
                    }
                    c2 = 65535;
                    break;
                case -148968596:
                    if (str.equals("turntableStatusUpdate")) {
                        c2 = 30;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -98444021:
                    if (str.equals("buyShelfProduct")) {
                        c2 = 'L';
                        break;
                    }
                    c2 = 65535;
                    break;
                case -21216891:
                    if (str.equals("postInterval")) {
                        c2 = 7;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 3052376:
                    if (str.equals("chat")) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 3172656:
                    if (str.equals("gift")) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 3641990:
                    if (str.equals("warn")) {
                        c2 = 4;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 16548271:
                    if (str.equals("userPrivateMessage")) {
                        c2 = '0';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 96667762:
                    if (str.equals("entry")) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 98509126:
                    if (str.equals("goOut")) {
                        c2 = '\n';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 99368259:
                    if (str.equals("liveAdminGoOut")) {
                        c2 = 21;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 102846135:
                    if (str.equals(ConstantUtils.LEAVE_TYPE)) {
                        c2 = '\t';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 106691808:
                    if (str.equals("pkEnd")) {
                        c2 = '+';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 129232527:
                    if (str.equals("grabGiftBox")) {
                        c2 = 23;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 132753966:
                    if (str.equals("firstKill")) {
                        c2 = '*';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 154838451:
                    if (str.equals("endExplainProduct")) {
                        c2 = 'K';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 188071978:
                    if (str.equals("audioPlay")) {
                        c2 = 'C';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 317295308:
                    if (str.equals("userGrade")) {
                        c2 = 16;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 395254178:
                    if (str.equals("nobilityTrumpetBroadcast")) {
                        c2 = 28;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 441119852:
                    if (str.equals("putGiftBox")) {
                        c2 = 22;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 441614241:
                    if (str.equals("intimateTaskShow")) {
                        c2 = '4';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 443530333:
                    if (str.equals("audioConnectInvite")) {
                        c2 = '=';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 487782924:
                    if (str.equals("liveAdminBanPost")) {
                        c2 = 20;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 692415848:
                    if (str.equals("audioConnectRefuse")) {
                        c2 = '?';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 692428113:
                    if (str.equals("lianmaiInviting")) {
                        c2 = '\"';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 720694193:
                    if (str.equals("intimateTaskChargeComplete")) {
                        c2 = '9';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 798249924:
                    if (str.equals("liveSetting")) {
                        c2 = 14;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 805483582:
                    if (str.equals("intimateTaskStart")) {
                        c2 = '3';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 842238472:
                    if (str.equals("hideShelf")) {
                        c2 = 'H';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1225787890:
                    if (str.equals("liveDrawStart")) {
                        c2 = '.';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1253899162:
                    if (str.equals("audioConnectApply")) {
                        c2 = '>';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1316826486:
                    if (str.equals("intimateTaskBidFailed")) {
                        c2 = '8';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1332305199:
                    if (str.equals("audioConnectSuccess")) {
                        c2 = ';';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1374344608:
                    if (str.equals("assistKing")) {
                        c2 = ',';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1453750945:
                    if (str.equals("updateGameRecommend")) {
                        c2 = 'G';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1536462846:
                    if (str.equals("audioQuiet")) {
                        c2 = '@';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1585377747:
                    if (str.equals("notifyFP")) {
                        c2 = '(';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1603829384:
                    if (str.equals("displayShelf")) {
                        c2 = 'I';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1614129402:
                    if (str.equals("startExplainProduct")) {
                        c2 = 'J';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1672224412:
                    if (str.equals("declineInviting")) {
                        c2 = '$';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1680327801:
                    if (str.equals("giftTrumpet")) {
                        c2 = 17;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1702862769:
                    if (str.equals("anchorBluetoothNotice")) {
                        c2 = 'M';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1982953673:
                    if (str.equals("lianmaiMatchSuccess")) {
                        c2 = '#';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 2021199175:
                    if (str.equals("grabGiftBoxNotified")) {
                        c2 = 24;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 2095840248:
                    if (str.equals("audioUserLike")) {
                        c2 = 'A';
                        break;
                    }
                    c2 = 65535;
                    break;
                default:
                    c2 = 65535;
                    break;
            }
            switch (c2) {
                case 0:
                    this.f14105d.offer(b2);
                    a(0);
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
                    if (this.f14108g.d() != null) {
                        this.f14108g.d().a(b2);
                        break;
                    }
                    break;
            }
        }
        ConcurrentLinkedQueue<String> concurrentLinkedQueue = this.f14109h;
        if (concurrentLinkedQueue != null && !concurrentLinkedQueue.isEmpty()) {
            a(2);
        }
    }

    public void c() {
        a(0);
    }

    public void d() {
        a(4);
    }

    public void e() {
        HandlerThread handlerThread = this.f14103b;
        if (handlerThread == null || !handlerThread.isAlive()) {
            this.f14103b = new HandlerThread("receiveMsgHandler");
            this.f14103b.setPriority(4);
            this.f14103b.start();
            this.f14104c = new Handler(this.f14103b.getLooper(), this);
        }
    }

    public void f() {
        Handler handler = this.f14104c;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        HandlerThread handlerThread = this.f14103b;
        if (handlerThread != null) {
            try {
                if (Build.VERSION.SDK_INT >= 18) {
                    handlerThread.quitSafely();
                } else {
                    handlerThread.quit();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        a();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        GiftItemEntity poll;
        GiftItemEntity giftItemEntity;
        int i2 = message.what;
        if (i2 == 0) {
            SocketMessageEvent poll2 = this.f14105d.poll();
            if (poll2 == null || this.f14108g.d() == null) {
                return true;
            }
            this.f14108g.d().a(poll2);
            return true;
        } else if (i2 == 2) {
            b();
            return true;
        } else if (i2 != 3) {
            if (i2 != 4 || !this.f14108g.f()) {
                return true;
            }
            ConcurrentLinkedQueue<GiftItemEntity> concurrentLinkedQueue = this.f14107f;
            if (concurrentLinkedQueue == null || concurrentLinkedQueue.isEmpty()) {
                giftItemEntity = this.f14106e.poll();
            } else {
                giftItemEntity = null;
                a(3);
            }
            if (giftItemEntity == null) {
                return true;
            }
            this.f14108g.a(false);
            if (this.f14108g.d() == null) {
                return true;
            }
            this.f14108g.d().a(giftItemEntity);
            return true;
        } else if (!this.f14108g.f() || (poll = this.f14107f.poll()) == null) {
            return true;
        } else {
            this.f14108g.a(false);
            if (this.f14108g.d() == null) {
                return true;
            }
            this.f14108g.d().a(poll);
            return true;
        }
    }

    public final void a(int i2) {
        HandlerThread handlerThread;
        Handler handler = this.f14104c;
        if (handler != null && !handler.hasMessages(i2) && (handlerThread = this.f14103b) != null && handlerThread.isAlive()) {
            this.f14104c.sendEmptyMessage(i2);
        }
    }

    public void a(GiftItemEntity giftItemEntity) {
        ConcurrentLinkedQueue<GiftItemEntity> concurrentLinkedQueue = this.f14107f;
        if (concurrentLinkedQueue != null && giftItemEntity != null) {
            if (concurrentLinkedQueue.size() == 50) {
                this.f14107f.poll();
            }
            this.f14107f.offer(giftItemEntity);
            a(3);
        }
    }

    public void b(GiftItemEntity giftItemEntity) {
        ConcurrentLinkedQueue<GiftItemEntity> concurrentLinkedQueue = this.f14106e;
        if (concurrentLinkedQueue != null && giftItemEntity != null) {
            if (concurrentLinkedQueue.size() == 50) {
                this.f14106e.poll();
            }
            this.f14106e.offer(giftItemEntity);
            a(4);
        }
    }

    public void a() {
        this.f14109h.clear();
        this.f14107f.clear();
        this.f14106e.clear();
        this.f14105d.clear();
    }
}
