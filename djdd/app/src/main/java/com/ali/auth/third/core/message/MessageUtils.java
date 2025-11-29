package com.ali.auth.third.core.message;

import android.content.Context;
import com.ali.auth.third.core.context.KernelContext;
import com.ali.auth.third.core.trace.SDKLogger;
import com.ali.auth.third.core.util.ResourceUtils;
import com.pgl.sys.ces.out.ISdkLite;
import java.text.MessageFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes.dex */
public class MessageUtils {

    /* renamed from: e  reason: collision with root package name */
    private static Message f955e;

    /* renamed from: f  reason: collision with root package name */
    private static Message f956f;

    /* renamed from: a  reason: collision with root package name */
    private static Map<Integer, Message> f951a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private static ReentrantReadWriteLock f952b = new ReentrantReadWriteLock();

    /* renamed from: g  reason: collision with root package name */
    private static final Object f957g = new Object();

    /* renamed from: c  reason: collision with root package name */
    private static final Message f953c = new Message();

    /* renamed from: d  reason: collision with root package name */
    private static final Message f954d = new Message();

    static {
        Message message = f953c;
        message.code = 1;
        message.message = m63("ᆯ᧠냍龐ጂ>鍨鶁⒵仨\udd2cﾛ皥ò\udd65ﾄ皵亵\udd65襻ᬍ⺧").intern();
        String intern = m63("ﵲ☈몠鶿㤘쎞ꯁ\uffdf盖二\udd0e\uffdf\ueefc㠦≉鷩\uf460⣧뼎굗ᑲ쏕\udd65ﾬ盁亃\udd65縌⧖\u1c85艅갮⠑㯠뼅꣗\ueefc㠦≉琈ṅ⤭뭪ꯙᦊⰿ룂넉皥人\udd20ﾌ皪亾\udd24ﾓ盰亭\udd36\uffdf㢎\u2b4f鎳").intern();
        message.action = intern;
        String intern2 = m63("盀").intern();
        message.type = intern2;
        Message message2 = f954d;
        message2.code = 2;
        message2.message = m63("ṅ㏪냍龐፳ᴙꡚ꙽㢎\udbd1嚪\uffdf盾仸\udd38").intern();
        message2.action = intern;
        message2.type = intern2;
    }

    private static Message a(int i2) {
        if (f955e == null) {
            synchronized (f957g) {
                if (f955e == null) {
                    f955e = b(1);
                    if (f955e == null) {
                        f955e = f953c;
                    }
                }
            }
        }
        try {
            Message message = (Message) f955e.clone();
            message.message = MessageFormat.format(message.message, String.valueOf(i2));
            return message;
        } catch (CloneNotSupportedException unused) {
            return f955e;
        }
    }

    private static Message a(String str) {
        if (f956f == null) {
            synchronized (f957g) {
                if (f956f == null) {
                    f956f = b(2);
                    if (f956f == null) {
                        f956f = f954d;
                    }
                }
            }
        }
        try {
            Message message = (Message) f956f.clone();
            message.message = MessageFormat.format(message.message, str);
            return message;
        } catch (CloneNotSupportedException unused) {
            return f956f;
        }
    }

    private static Message b(int i2) {
        String str;
        String intern;
        String intern2 = m63("盚亼\udd3cﾏ盠").intern();
        String intern3 = m63("盚亩\udd26ﾋ盬产\udd2b").intern();
        String intern4 = m63("盚亥\udd20ﾌ盶亩\udd22ﾚ").intern();
        String intern5 = m63("盶亼\udd37ﾖ盫亯").intern();
        String intern6 = m63("盤亽\udd31ﾗ盚亻\udd21ﾔ盚亥\udd20ﾌ盶亩\udd22ﾚ盚").intern();
        try {
            Context applicationContext = KernelContext.getApplicationContext();
            if (ResourceUtils.getIdentifier(applicationContext, intern5, intern6 + i2 + intern4) == 0) {
                return null;
            }
            Message message = new Message();
            message.code = i2;
            Context applicationContext2 = KernelContext.getApplicationContext();
            message.message = ResourceUtils.getString(applicationContext2, intern6 + i2 + intern4);
            Context applicationContext3 = KernelContext.getApplicationContext();
            if (ResourceUtils.getIdentifier(applicationContext3, intern5, intern6 + i2 + intern3) != 0) {
                Context applicationContext4 = KernelContext.getApplicationContext();
                str = ResourceUtils.getString(applicationContext4, intern6 + i2 + intern3);
            } else {
                str = "";
            }
            message.action = str;
            Context applicationContext5 = KernelContext.getApplicationContext();
            if (ResourceUtils.getIdentifier(applicationContext5, intern5, intern6 + i2 + intern2) != 0) {
                Context applicationContext6 = KernelContext.getApplicationContext();
                intern = ResourceUtils.getString(applicationContext6, intern6 + i2 + intern2);
            } else {
                intern = m63("盌").intern();
            }
            message.type = intern;
            return message;
        } catch (Exception e2) {
            SDKLogger.e(m63("目亭\udd37ﾑ盠交").intern(), m63("盃亩\udd2cﾓ皥亼\udd2a\uffdf盢亭\udd31\uffdf盨亭\udd36ﾌ盤亯\udd20\uffdf盪亮\udd65ﾋ盭亭\udd65ﾜ盪京\udd20\uffdf").intern() + i2 + m63("皩仨\udd31ﾗ盠仨\udd20ﾍ盷产\udd37\uffdf盨亭\udd36ﾌ盤亯\udd20\uffdf盬亻\udd65").intern() + e2.getMessage());
            return null;
        }
    }

    public static Message createMessage(int i2, Object... objArr) {
        try {
            f952b.readLock().lock();
            Message message = f951a.get(Integer.valueOf(i2));
            if (message == null) {
                f952b.readLock().unlock();
                f952b.writeLock().lock();
                message = b(i2);
                if (message != null) {
                    f951a.put(Integer.valueOf(i2), message);
                }
                f952b.readLock().lock();
                f952b.writeLock().unlock();
            }
            if (message == null) {
                Message a2 = a(i2);
                f952b.readLock().unlock();
                return a2;
            } else if (objArr.length == 0) {
                f952b.readLock().unlock();
                return message;
            } else {
                Message message2 = (Message) message.clone();
                message2.message = MessageFormat.format(message.message, objArr);
                f952b.readLock().unlock();
                return message2;
            }
        } catch (Exception e2) {
            return a(e2.getMessage());
        }
    }

    public static String getMessageContent(int i2, Object... objArr) {
        try {
            f952b.readLock().lock();
            Message message = f951a.get(Integer.valueOf(i2));
            if (message == null) {
                f952b.readLock().unlock();
                f952b.writeLock().lock();
                message = b(i2);
                if (message != null) {
                    f951a.put(Integer.valueOf(i2), message);
                }
                f952b.readLock().lock();
                f952b.writeLock().unlock();
            }
            if (message == null) {
                String str = a(i2).message;
                f952b.readLock().unlock();
                return str;
            }
            String format = MessageFormat.format(message.message, objArr);
            f952b.readLock().unlock();
            return format;
        } catch (Exception e2) {
            return a(e2.getMessage()).message;
        }
    }

    /* renamed from: ًًًًٍٍٍٍَُُُُِّّٟٟٜٜٜٖٞ٘٘ٞٝٔٙٔٔٙٛٛٗٝٙٔٗٝ  reason: not valid java name and contains not printable characters */
    private static int m62(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1664385814);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٍٍٍََََِّّْْٖٟٕٕٖٜٛٙٓٝٞٚٔٝٞٔٚٛٓٔٓٗٚٙٓ  reason: not valid java name and contains not printable characters */
    private static String m63(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 30341));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 20168));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 56645));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
