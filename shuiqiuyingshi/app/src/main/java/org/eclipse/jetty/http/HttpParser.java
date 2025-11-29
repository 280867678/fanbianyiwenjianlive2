package org.eclipse.jetty.http;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import org.eclipse.jetty.io.Buffer;
import org.eclipse.jetty.io.BufferCache;
import org.eclipse.jetty.io.BufferUtil;
import org.eclipse.jetty.io.Buffers;
import org.eclipse.jetty.io.ByteArrayBuffer;
import org.eclipse.jetty.io.EndPoint;
import org.eclipse.jetty.io.EofException;
import org.eclipse.jetty.io.View;
import org.eclipse.jetty.io.bio.StreamEndPoint;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

/* loaded from: classes5.dex */
public class HttpParser implements Parser {
    private static final Logger LOG = Log.getLogger(HttpParser.class);
    public static final int STATE_CHUNK = 6;
    public static final int STATE_CHUNKED_CONTENT = 3;
    public static final int STATE_CHUNK_PARAMS = 5;
    public static final int STATE_CHUNK_SIZE = 4;
    public static final int STATE_CONTENT = 2;
    public static final int STATE_END = 0;
    public static final int STATE_END0 = -8;
    public static final int STATE_END1 = -7;
    public static final int STATE_EOF_CONTENT = 1;
    public static final int STATE_FIELD0 = -13;
    public static final int STATE_FIELD2 = -6;
    public static final int STATE_HEADER = -5;
    public static final int STATE_HEADER_IN_NAME = -3;
    public static final int STATE_HEADER_IN_VALUE = -1;
    public static final int STATE_HEADER_NAME = -4;
    public static final int STATE_HEADER_VALUE = -2;
    public static final int STATE_SEEKING_EOF = 7;
    public static final int STATE_SPACE1 = -12;
    public static final int STATE_SPACE2 = -9;
    public static final int STATE_START = -14;
    public static final int STATE_STATUS = -11;
    public static final int STATE_URI = -10;
    private Buffer _body;
    private Buffer _buffer;
    private final Buffers _buffers;
    private BufferCache.CachedBuffer _cached;
    protected int _chunkLength;
    protected int _chunkPosition;
    protected long _contentLength;
    protected long _contentPosition;
    protected final View _contentView;
    private final EndPoint _endp;
    protected byte _eol;
    private boolean _forceContentBuffer;
    private final EventHandler _handler;
    private boolean _headResponse;
    private Buffer _header;
    protected int _length;
    private String _multiLineValue;
    private boolean _persistent;
    private int _responseStatus;
    protected int _state;
    private final View.CaseInsensitive _tok0;
    private final View.CaseInsensitive _tok1;

    /* loaded from: classes5.dex */
    public static abstract class EventHandler {
        public abstract void content(Buffer buffer) throws IOException;

        public void earlyEOF() {
        }

        public void headerComplete() throws IOException {
        }

        public void messageComplete(long j) throws IOException {
        }

        public void parsedHeader(Buffer buffer, Buffer buffer2) throws IOException {
        }

        public abstract void startRequest(Buffer buffer, Buffer buffer2, Buffer buffer3) throws IOException;

        public abstract void startResponse(Buffer buffer, int i, Buffer buffer2) throws IOException;
    }

    public HttpParser(Buffer buffer, EventHandler eventHandler) {
        this._contentView = new View();
        this._state = -14;
        this._endp = null;
        this._buffers = null;
        this._header = buffer;
        this._buffer = buffer;
        this._handler = eventHandler;
        this._tok0 = new View.CaseInsensitive(buffer);
        this._tok1 = new View.CaseInsensitive(this._header);
    }

    public HttpParser(Buffers buffers, EndPoint endPoint, EventHandler eventHandler) {
        this._contentView = new View();
        this._state = -14;
        this._buffers = buffers;
        this._endp = endPoint;
        this._handler = eventHandler;
        this._tok0 = new View.CaseInsensitive();
        this._tok1 = new View.CaseInsensitive();
    }

    public long getContentLength() {
        return this._contentLength;
    }

    public long getContentRead() {
        return this._contentPosition;
    }

    public void setHeadResponse(boolean z) {
        this._headResponse = z;
    }

    public int getState() {
        return this._state;
    }

    public boolean inContentState() {
        return this._state > 0;
    }

    public boolean inHeaderState() {
        return this._state < 0;
    }

    public boolean isChunking() {
        return this._contentLength == -2;
    }

    @Override // org.eclipse.jetty.http.Parser
    public boolean isIdle() {
        return isState(-14);
    }

    @Override // org.eclipse.jetty.http.Parser
    public boolean isComplete() {
        return isState(0);
    }

    @Override // org.eclipse.jetty.http.Parser
    public boolean isMoreInBuffer() throws IOException {
        Buffer buffer;
        Buffer buffer2 = this._header;
        return (buffer2 != null && buffer2.hasContent()) || ((buffer = this._body) != null && buffer.hasContent());
    }

    public boolean isState(int i) {
        return this._state == i;
    }

    @Override // org.eclipse.jetty.http.Parser
    public boolean isPersistent() {
        return this._persistent;
    }

    @Override // org.eclipse.jetty.http.Parser
    public void setPersistent(boolean z) {
        this._persistent = z;
        if (!z) {
            int i = this._state;
            if (i != 0 && i != -14) {
                return;
            }
            this._state = 7;
        }
    }

    public void parse() throws IOException {
        if (this._state == 0) {
            reset();
        }
        if (this._state != -14) {
            throw new IllegalStateException("!START");
        }
        while (this._state != 0 && parseNext() >= 0) {
        }
    }

    @Override // org.eclipse.jetty.http.Parser
    public boolean parseAvailable() throws IOException {
        Buffer buffer;
        boolean z = parseNext() > 0;
        while (!isComplete() && (buffer = this._buffer) != null && buffer.length() > 0 && !this._contentView.hasContent()) {
            z |= parseNext() > 0;
        }
        return z;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x06dd, code lost:
        r3 = r17._responseStatus;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x06df, code lost:
        if (r3 <= 0) goto L346;
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x06e3, code lost:
        if (r17._headResponse == false) goto L346;
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x06e7, code lost:
        if (r17._persistent != false) goto L345;
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x06eb, code lost:
        if (r3 < 100) goto L343;
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x06ef, code lost:
        if (r3 >= 200) goto L343;
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x06f2, code lost:
        r3 = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x06f5, code lost:
        r17._state = r3;
        r17._handler.messageComplete(r17._contentLength);
     */
    /* JADX WARN: Code restructure failed: missing block: B:345:0x06f4, code lost:
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x06fe, code lost:
        r3 = r17._buffer.length();
        r5 = r17._state;
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x0706, code lost:
        r6 = r17._state;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x0708, code lost:
        if (r6 <= 0) goto L502;
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x070a, code lost:
        if (r3 <= 0) goto L500;
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x070c, code lost:
        if (r5 == r6) goto L352;
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x070e, code lost:
        r4 = r4 + 1;
        r5 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x0713, code lost:
        if (r17._eol != 13) goto L499;
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x071d, code lost:
        if (r17._buffer.peek() != 10) goto L356;
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x072e, code lost:
        r17._eol = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x0733, code lost:
        switch(r17._state) {
            case 1: goto L493;
            case 2: goto L472;
            case 3: goto L460;
            case 4: goto L413;
            case 5: goto L392;
            case 6: goto L384;
            case 7: goto L367;
            default: goto L359;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x094a, code lost:
        r3 = r17._buffer.length();
     */
    /* JADX WARN: Code restructure failed: missing block: B:368:0x0748, code lost:
        if (r17._buffer.length() <= 2) goto L372;
     */
    /* JADX WARN: Code restructure failed: missing block: B:369:0x074a, code lost:
        r17._state = 0;
        r17._endp.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x0774, code lost:
        r17._buffer.clear();
     */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x0758, code lost:
        if (r17._buffer.length() <= 0) goto L383;
     */
    /* JADX WARN: Code restructure failed: missing block: B:375:0x0764, code lost:
        if (java.lang.Character.isWhitespace(r17._buffer.get()) != false) goto L382;
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x0767, code lost:
        r17._state = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x0769, code lost:
        r17._endp.close();
        r17._buffer.clear();
     */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x077a, code lost:
        r6 = r17._chunkLength - r17._chunkPosition;
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x0780, code lost:
        if (r6 != 0) goto L387;
     */
    /* JADX WARN: Code restructure failed: missing block: B:386:0x0782, code lost:
        r17._state = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:388:0x0786, code lost:
        if (r3 <= r6) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:389:0x0788, code lost:
        r3 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:390:0x0789, code lost:
        r2 = r17._buffer.get(r3);
        r17._contentPosition += r2.length();
        r17._chunkPosition += r2.length();
        r17._contentView.update(r2);
        r17._handler.content(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:391:0x07ad, code lost:
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:392:0x07ae, code lost:
        r3 = r17._buffer.get();
     */
    /* JADX WARN: Code restructure failed: missing block: B:393:0x07b5, code lost:
        if (r3 == 13) goto L397;
     */
    /* JADX WARN: Code restructure failed: missing block: B:395:0x07b9, code lost:
        if (r3 != 10) goto L371;
     */
    /* JADX WARN: Code restructure failed: missing block: B:397:0x07c1, code lost:
        r17._eol = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:398:0x07c5, code lost:
        if (r17._chunkLength != 0) goto L399;
     */
    /* JADX WARN: Code restructure failed: missing block: B:399:0x07f5, code lost:
        r17._state = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:401:0x07c7, code lost:
        if (r3 != 13) goto L407;
     */
    /* JADX WARN: Code restructure failed: missing block: B:403:0x07cf, code lost:
        if (r17._buffer.hasContent() == false) goto L407;
     */
    /* JADX WARN: Code restructure failed: missing block: B:405:0x07d9, code lost:
        if (r17._buffer.peek() != 10) goto L407;
     */
    /* JADX WARN: Code restructure failed: missing block: B:406:0x07db, code lost:
        r17._eol = r17._buffer.get();
     */
    /* JADX WARN: Code restructure failed: missing block: B:408:0x07e5, code lost:
        if (r17._persistent == false) goto L412;
     */
    /* JADX WARN: Code restructure failed: missing block: B:409:0x07e7, code lost:
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:410:0x07ea, code lost:
        r17._state = r2;
        r17._handler.messageComplete(r17._contentPosition);
     */
    /* JADX WARN: Code restructure failed: missing block: B:411:0x07f4, code lost:
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:412:0x07e9, code lost:
        r2 = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:413:0x07f9, code lost:
        r3 = r17._buffer.get();
     */
    /* JADX WARN: Code restructure failed: missing block: B:414:0x0800, code lost:
        if (r3 == 13) goto L444;
     */
    /* JADX WARN: Code restructure failed: missing block: B:416:0x0804, code lost:
        if (r3 != 10) goto L418;
     */
    /* JADX WARN: Code restructure failed: missing block: B:418:0x0807, code lost:
        if (r3 <= 32) goto L442;
     */
    /* JADX WARN: Code restructure failed: missing block: B:420:0x080b, code lost:
        if (r3 != 59) goto L422;
     */
    /* JADX WARN: Code restructure failed: missing block: B:423:0x0810, code lost:
        if (r3 < 48) goto L428;
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x0814, code lost:
        if (r3 > 57) goto L428;
     */
    /* JADX WARN: Code restructure failed: missing block: B:426:0x0816, code lost:
        r17._chunkLength = (r17._chunkLength * 16) + (r3 - 48);
     */
    /* JADX WARN: Code restructure failed: missing block: B:429:0x0824, code lost:
        if (r3 < 97) goto L433;
     */
    /* JADX WARN: Code restructure failed: missing block: B:431:0x0828, code lost:
        if (r3 > 102) goto L433;
     */
    /* JADX WARN: Code restructure failed: missing block: B:432:0x082a, code lost:
        r17._chunkLength = (r17._chunkLength * 16) + ((r3 + 10) - 97);
     */
    /* JADX WARN: Code restructure failed: missing block: B:434:0x0838, code lost:
        if (r3 < 65) goto L441;
     */
    /* JADX WARN: Code restructure failed: missing block: B:436:0x083c, code lost:
        if (r3 > 70) goto L438;
     */
    /* JADX WARN: Code restructure failed: missing block: B:437:0x083e, code lost:
        r17._chunkLength = (r17._chunkLength * 16) + ((r3 + 10) - 65);
     */
    /* JADX WARN: Code restructure failed: missing block: B:440:0x0860, code lost:
        throw new java.io.IOException("bad chunk char: " + ((int) r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:442:0x0861, code lost:
        r17._state = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:444:0x0869, code lost:
        r17._eol = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:445:0x0870, code lost:
        if (r17._chunkLength != 0) goto L446;
     */
    /* JADX WARN: Code restructure failed: missing block: B:446:0x08a0, code lost:
        r17._state = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:448:0x0872, code lost:
        if (r3 != 13) goto L454;
     */
    /* JADX WARN: Code restructure failed: missing block: B:450:0x087a, code lost:
        if (r17._buffer.hasContent() == false) goto L454;
     */
    /* JADX WARN: Code restructure failed: missing block: B:452:0x0884, code lost:
        if (r17._buffer.peek() != 10) goto L454;
     */
    /* JADX WARN: Code restructure failed: missing block: B:453:0x0886, code lost:
        r17._eol = r17._buffer.get();
     */
    /* JADX WARN: Code restructure failed: missing block: B:455:0x0890, code lost:
        if (r17._persistent == false) goto L459;
     */
    /* JADX WARN: Code restructure failed: missing block: B:456:0x0892, code lost:
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:457:0x0895, code lost:
        r17._state = r2;
        r17._handler.messageComplete(r17._contentPosition);
     */
    /* JADX WARN: Code restructure failed: missing block: B:458:0x089f, code lost:
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:459:0x0894, code lost:
        r2 = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:460:0x08a4, code lost:
        r3 = r17._buffer.peek();
     */
    /* JADX WARN: Code restructure failed: missing block: B:461:0x08b0, code lost:
        if (r3 == 13) goto L471;
     */
    /* JADX WARN: Code restructure failed: missing block: B:462:0x08b2, code lost:
        if (r3 != 10) goto L464;
     */
    /* JADX WARN: Code restructure failed: missing block: B:464:0x08b5, code lost:
        if (r3 > 32) goto L467;
     */
    /* JADX WARN: Code restructure failed: missing block: B:465:0x08b7, code lost:
        r17._buffer.get();
     */
    /* JADX WARN: Code restructure failed: missing block: B:468:0x08be, code lost:
        r17._chunkLength = 0;
        r17._chunkPosition = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:470:0x08c3, code lost:
        r17._state = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:471:0x08c6, code lost:
        r17._eol = r17._buffer.get();
     */
    /* JADX WARN: Code restructure failed: missing block: B:473:0x08d1, code lost:
        r4 = r17._contentLength;
        r6 = r17._contentPosition;
        r4 = r4 - r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:474:0x08da, code lost:
        if (r4 != 0) goto L481;
     */
    /* JADX WARN: Code restructure failed: missing block: B:476:0x08de, code lost:
        if (r17._persistent == false) goto L480;
     */
    /* JADX WARN: Code restructure failed: missing block: B:477:0x08e0, code lost:
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:478:0x08e3, code lost:
        r17._state = r3;
        r17._handler.messageComplete(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:479:0x08eb, code lost:
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:480:0x08e2, code lost:
        r3 = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:482:0x08ef, code lost:
        if (r3 <= r4) goto L484;
     */
    /* JADX WARN: Code restructure failed: missing block: B:483:0x08f1, code lost:
        r3 = (int) r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:484:0x08f2, code lost:
        r2 = r17._buffer.get(r3);
        r17._contentPosition += r2.length();
        r17._contentView.update(r2);
        r17._handler.content(r2);
        r2 = r17._contentPosition;
     */
    /* JADX WARN: Code restructure failed: missing block: B:485:0x0912, code lost:
        if (r2 != r17._contentLength) goto L492;
     */
    /* JADX WARN: Code restructure failed: missing block: B:487:0x0916, code lost:
        if (r17._persistent == false) goto L491;
     */
    /* JADX WARN: Code restructure failed: missing block: B:488:0x0918, code lost:
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:489:0x091b, code lost:
        r17._state = r4;
        r17._handler.messageComplete(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:490:0x0922, code lost:
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:491:0x091a, code lost:
        r4 = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:492:?, code lost:
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:494:0x0924, code lost:
        r2 = r17._buffer;
        r2 = r2.get(r2.length());
        r17._contentPosition += r2.length();
        r17._contentView.update(r2);
        r17._handler.content(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:495:0x0943, code lost:
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:497:0x071f, code lost:
        r17._eol = r17._buffer.get();
        r3 = r17._buffer.length();
     */
    /* JADX WARN: Code restructure failed: missing block: B:501:0x094d, code lost:
        return r4;
     */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0474 A[Catch: HttpException -> 0x094e, TryCatch #4 {HttpException -> 0x094e, blocks: (B:46:0x012c, B:51:0x0132, B:53:0x0136, B:55:0x013e, B:56:0x0153, B:58:0x0157, B:59:0x015f, B:60:0x0191, B:61:0x0196, B:66:0x01a1, B:68:0x01a5, B:69:0x01aa, B:70:0x01bd, B:72:0x01c1, B:74:0x01c9, B:75:0x01de, B:77:0x01e2, B:78:0x01ea, B:79:0x021c, B:86:0x022e, B:87:0x0238, B:89:0x023c, B:91:0x0240, B:92:0x0254, B:93:0x025a, B:95:0x025e, B:96:0x0272, B:97:0x0278, B:104:0x0289, B:106:0x0290, B:107:0x0295, B:108:0x02a9, B:110:0x02ad, B:112:0x02b1, B:113:0x02c5, B:114:0x02cb, B:116:0x02cf, B:117:0x02e3, B:122:0x02f1, B:124:0x02f5, B:126:0x02fd, B:128:0x0305, B:130:0x03ef, B:134:0x03fb, B:136:0x0408, B:138:0x041a, B:142:0x0436, B:150:0x0446, B:152:0x046e, B:154:0x0474, B:156:0x047c, B:158:0x0486, B:159:0x048e, B:166:0x04a3, B:169:0x04ad, B:171:0x04b6, B:177:0x04c4, B:180:0x04cf, B:181:0x04d8, B:182:0x049b, B:183:0x044b, B:193:0x0462, B:194:0x0467, B:196:0x0309, B:199:0x0318, B:201:0x031e, B:202:0x0327, B:210:0x033c, B:214:0x0342, B:217:0x034e, B:220:0x0353, B:221:0x0360, B:222:0x0361, B:224:0x0370, B:225:0x0373, B:227:0x037f, B:228:0x0382, B:232:0x038b, B:233:0x0393, B:234:0x0394, B:241:0x03a3, B:244:0x03aa, B:246:0x03b8, B:252:0x03d1, B:253:0x03cb, B:255:0x03ce, B:258:0x03d5, B:259:0x0321, B:260:0x030f, B:261:0x04e2, B:265:0x04ef, B:267:0x04f3, B:268:0x0525, B:271:0x0534, B:273:0x0509, B:278:0x0556, B:280:0x055a, B:282:0x0585, B:284:0x05a9, B:286:0x05b5, B:290:0x05d2, B:293:0x05fc, B:298:0x061d, B:301:0x062e, B:302:0x0658, B:309:0x0669, B:310:0x0670, B:311:0x0671, B:313:0x067a, B:314:0x0684, B:316:0x068c, B:319:0x06ac, B:325:0x06c0, B:326:0x06c7, B:327:0x06c8, B:330:0x06d3, B:332:0x06dd, B:334:0x06e1, B:336:0x06e5, B:344:0x06f5, B:346:0x06fe, B:347:0x0706, B:351:0x070e, B:352:0x0711, B:354:0x0715, B:497:0x071f, B:357:0x072e, B:358:0x0733, B:363:0x0944, B:367:0x0741, B:369:0x074a, B:370:0x0774, B:372:0x0752, B:374:0x075a, B:379:0x0769, B:384:0x077a, B:386:0x0782, B:390:0x0789, B:392:0x07ae, B:397:0x07c1, B:402:0x07c9, B:404:0x07d1, B:406:0x07db, B:407:0x07e3, B:410:0x07ea, B:399:0x07f5, B:413:0x07f9, B:426:0x0816, B:432:0x082a, B:437:0x083e, B:439:0x084a, B:440:0x0860, B:442:0x0861, B:444:0x0869, B:449:0x0874, B:451:0x087c, B:453:0x0886, B:454:0x088e, B:457:0x0895, B:446:0x08a0, B:460:0x08a4, B:465:0x08b7, B:470:0x08c3, B:471:0x08c6, B:473:0x08d1, B:475:0x08dc, B:478:0x08e3, B:481:0x08ec, B:483:0x08f1, B:484:0x08f2, B:486:0x0914, B:489:0x091b, B:494:0x0924), top: B:45:0x012c, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x04d8 A[Catch: HttpException -> 0x094e, TryCatch #4 {HttpException -> 0x094e, blocks: (B:46:0x012c, B:51:0x0132, B:53:0x0136, B:55:0x013e, B:56:0x0153, B:58:0x0157, B:59:0x015f, B:60:0x0191, B:61:0x0196, B:66:0x01a1, B:68:0x01a5, B:69:0x01aa, B:70:0x01bd, B:72:0x01c1, B:74:0x01c9, B:75:0x01de, B:77:0x01e2, B:78:0x01ea, B:79:0x021c, B:86:0x022e, B:87:0x0238, B:89:0x023c, B:91:0x0240, B:92:0x0254, B:93:0x025a, B:95:0x025e, B:96:0x0272, B:97:0x0278, B:104:0x0289, B:106:0x0290, B:107:0x0295, B:108:0x02a9, B:110:0x02ad, B:112:0x02b1, B:113:0x02c5, B:114:0x02cb, B:116:0x02cf, B:117:0x02e3, B:122:0x02f1, B:124:0x02f5, B:126:0x02fd, B:128:0x0305, B:130:0x03ef, B:134:0x03fb, B:136:0x0408, B:138:0x041a, B:142:0x0436, B:150:0x0446, B:152:0x046e, B:154:0x0474, B:156:0x047c, B:158:0x0486, B:159:0x048e, B:166:0x04a3, B:169:0x04ad, B:171:0x04b6, B:177:0x04c4, B:180:0x04cf, B:181:0x04d8, B:182:0x049b, B:183:0x044b, B:193:0x0462, B:194:0x0467, B:196:0x0309, B:199:0x0318, B:201:0x031e, B:202:0x0327, B:210:0x033c, B:214:0x0342, B:217:0x034e, B:220:0x0353, B:221:0x0360, B:222:0x0361, B:224:0x0370, B:225:0x0373, B:227:0x037f, B:228:0x0382, B:232:0x038b, B:233:0x0393, B:234:0x0394, B:241:0x03a3, B:244:0x03aa, B:246:0x03b8, B:252:0x03d1, B:253:0x03cb, B:255:0x03ce, B:258:0x03d5, B:259:0x0321, B:260:0x030f, B:261:0x04e2, B:265:0x04ef, B:267:0x04f3, B:268:0x0525, B:271:0x0534, B:273:0x0509, B:278:0x0556, B:280:0x055a, B:282:0x0585, B:284:0x05a9, B:286:0x05b5, B:290:0x05d2, B:293:0x05fc, B:298:0x061d, B:301:0x062e, B:302:0x0658, B:309:0x0669, B:310:0x0670, B:311:0x0671, B:313:0x067a, B:314:0x0684, B:316:0x068c, B:319:0x06ac, B:325:0x06c0, B:326:0x06c7, B:327:0x06c8, B:330:0x06d3, B:332:0x06dd, B:334:0x06e1, B:336:0x06e5, B:344:0x06f5, B:346:0x06fe, B:347:0x0706, B:351:0x070e, B:352:0x0711, B:354:0x0715, B:497:0x071f, B:357:0x072e, B:358:0x0733, B:363:0x0944, B:367:0x0741, B:369:0x074a, B:370:0x0774, B:372:0x0752, B:374:0x075a, B:379:0x0769, B:384:0x077a, B:386:0x0782, B:390:0x0789, B:392:0x07ae, B:397:0x07c1, B:402:0x07c9, B:404:0x07d1, B:406:0x07db, B:407:0x07e3, B:410:0x07ea, B:399:0x07f5, B:413:0x07f9, B:426:0x0816, B:432:0x082a, B:437:0x083e, B:439:0x084a, B:440:0x0860, B:442:0x0861, B:444:0x0869, B:449:0x0874, B:451:0x087c, B:453:0x0886, B:454:0x088e, B:457:0x0895, B:446:0x08a0, B:460:0x08a4, B:465:0x08b7, B:470:0x08c3, B:471:0x08c6, B:473:0x08d1, B:475:0x08dc, B:478:0x08e3, B:481:0x08ec, B:483:0x08f1, B:484:0x08f2, B:486:0x0914, B:489:0x091b, B:494:0x0924), top: B:45:0x012c, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x049b A[Catch: HttpException -> 0x094e, TryCatch #4 {HttpException -> 0x094e, blocks: (B:46:0x012c, B:51:0x0132, B:53:0x0136, B:55:0x013e, B:56:0x0153, B:58:0x0157, B:59:0x015f, B:60:0x0191, B:61:0x0196, B:66:0x01a1, B:68:0x01a5, B:69:0x01aa, B:70:0x01bd, B:72:0x01c1, B:74:0x01c9, B:75:0x01de, B:77:0x01e2, B:78:0x01ea, B:79:0x021c, B:86:0x022e, B:87:0x0238, B:89:0x023c, B:91:0x0240, B:92:0x0254, B:93:0x025a, B:95:0x025e, B:96:0x0272, B:97:0x0278, B:104:0x0289, B:106:0x0290, B:107:0x0295, B:108:0x02a9, B:110:0x02ad, B:112:0x02b1, B:113:0x02c5, B:114:0x02cb, B:116:0x02cf, B:117:0x02e3, B:122:0x02f1, B:124:0x02f5, B:126:0x02fd, B:128:0x0305, B:130:0x03ef, B:134:0x03fb, B:136:0x0408, B:138:0x041a, B:142:0x0436, B:150:0x0446, B:152:0x046e, B:154:0x0474, B:156:0x047c, B:158:0x0486, B:159:0x048e, B:166:0x04a3, B:169:0x04ad, B:171:0x04b6, B:177:0x04c4, B:180:0x04cf, B:181:0x04d8, B:182:0x049b, B:183:0x044b, B:193:0x0462, B:194:0x0467, B:196:0x0309, B:199:0x0318, B:201:0x031e, B:202:0x0327, B:210:0x033c, B:214:0x0342, B:217:0x034e, B:220:0x0353, B:221:0x0360, B:222:0x0361, B:224:0x0370, B:225:0x0373, B:227:0x037f, B:228:0x0382, B:232:0x038b, B:233:0x0393, B:234:0x0394, B:241:0x03a3, B:244:0x03aa, B:246:0x03b8, B:252:0x03d1, B:253:0x03cb, B:255:0x03ce, B:258:0x03d5, B:259:0x0321, B:260:0x030f, B:261:0x04e2, B:265:0x04ef, B:267:0x04f3, B:268:0x0525, B:271:0x0534, B:273:0x0509, B:278:0x0556, B:280:0x055a, B:282:0x0585, B:284:0x05a9, B:286:0x05b5, B:290:0x05d2, B:293:0x05fc, B:298:0x061d, B:301:0x062e, B:302:0x0658, B:309:0x0669, B:310:0x0670, B:311:0x0671, B:313:0x067a, B:314:0x0684, B:316:0x068c, B:319:0x06ac, B:325:0x06c0, B:326:0x06c7, B:327:0x06c8, B:330:0x06d3, B:332:0x06dd, B:334:0x06e1, B:336:0x06e5, B:344:0x06f5, B:346:0x06fe, B:347:0x0706, B:351:0x070e, B:352:0x0711, B:354:0x0715, B:497:0x071f, B:357:0x072e, B:358:0x0733, B:363:0x0944, B:367:0x0741, B:369:0x074a, B:370:0x0774, B:372:0x0752, B:374:0x075a, B:379:0x0769, B:384:0x077a, B:386:0x0782, B:390:0x0789, B:392:0x07ae, B:397:0x07c1, B:402:0x07c9, B:404:0x07d1, B:406:0x07db, B:407:0x07e3, B:410:0x07ea, B:399:0x07f5, B:413:0x07f9, B:426:0x0816, B:432:0x082a, B:437:0x083e, B:439:0x084a, B:440:0x0860, B:442:0x0861, B:444:0x0869, B:449:0x0874, B:451:0x087c, B:453:0x0886, B:454:0x088e, B:457:0x0895, B:446:0x08a0, B:460:0x08a4, B:465:0x08b7, B:470:0x08c3, B:471:0x08c6, B:473:0x08d1, B:475:0x08dc, B:478:0x08e3, B:481:0x08ec, B:483:0x08f1, B:484:0x08f2, B:486:0x0914, B:489:0x091b, B:494:0x0924), top: B:45:0x012c, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00f3 A[Catch: HttpException -> 0x0952, TryCatch #2 {HttpException -> 0x0952, blocks: (B:3:0x0004, B:7:0x0009, B:9:0x000d, B:10:0x0013, B:12:0x0019, B:14:0x0021, B:16:0x0029, B:512:0x00d8, B:20:0x00e1, B:21:0x00e9, B:23:0x00f3, B:26:0x00f9, B:27:0x00fc, B:30:0x010a, B:35:0x010e, B:36:0x0113, B:37:0x0114, B:243:0x03a7, B:378:0x0767, B:468:0x08be, B:514:0x0069, B:516:0x006f, B:518:0x0077, B:520:0x007b, B:521:0x0099, B:525:0x00a1, B:527:0x00a7, B:528:0x00ac, B:530:0x00c2, B:532:0x00c8, B:535:0x00cf, B:536:0x00d4, B:538:0x00d6, B:539:0x00b4, B:540:0x00be, B:545:0x0059), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:503:0x06dd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:530:0x00c2 A[Catch: HttpException -> 0x0952, TryCatch #2 {HttpException -> 0x0952, blocks: (B:3:0x0004, B:7:0x0009, B:9:0x000d, B:10:0x0013, B:12:0x0019, B:14:0x0021, B:16:0x0029, B:512:0x00d8, B:20:0x00e1, B:21:0x00e9, B:23:0x00f3, B:26:0x00f9, B:27:0x00fc, B:30:0x010a, B:35:0x010e, B:36:0x0113, B:37:0x0114, B:243:0x03a7, B:378:0x0767, B:468:0x08be, B:514:0x0069, B:516:0x006f, B:518:0x0077, B:520:0x007b, B:521:0x0099, B:525:0x00a1, B:527:0x00a7, B:528:0x00ac, B:530:0x00c2, B:532:0x00c8, B:535:0x00cf, B:536:0x00d4, B:538:0x00d6, B:539:0x00b4, B:540:0x00be, B:545:0x0059), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:538:0x00d6 A[Catch: HttpException -> 0x0952, TryCatch #2 {HttpException -> 0x0952, blocks: (B:3:0x0004, B:7:0x0009, B:9:0x000d, B:10:0x0013, B:12:0x0019, B:14:0x0021, B:16:0x0029, B:512:0x00d8, B:20:0x00e1, B:21:0x00e9, B:23:0x00f3, B:26:0x00f9, B:27:0x00fc, B:30:0x010a, B:35:0x010e, B:36:0x0113, B:37:0x0114, B:243:0x03a7, B:378:0x0767, B:468:0x08be, B:514:0x0069, B:516:0x006f, B:518:0x0077, B:520:0x007b, B:521:0x0099, B:525:0x00a1, B:527:0x00a7, B:528:0x00ac, B:530:0x00c2, B:532:0x00c8, B:535:0x00cf, B:536:0x00d4, B:538:0x00d6, B:539:0x00b4, B:540:0x00be, B:545:0x0059), top: B:2:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int parseNext() throws IOException {
        HttpException httpException;
        IOException iOException;
        int i;
        int i2;
        int length;
        int i3;
        byte b2;
        Buffer buffer;
        int i4;
        long j;
        int i5;
        int i6;
        int i7;
        boolean z = false;
        byte b3 = 0;
        try {
            if (this._state == 0) {
                return 0;
            }
            if (this._buffer == null) {
                this._buffer = getHeaderBuffer();
            }
            int i8 = 1;
            if (this._state == 2) {
                long j2 = this._contentPosition;
                if (j2 == this._contentLength) {
                    this._state = 0;
                    this._handler.messageComplete(j2);
                    return 1;
                }
            }
            int length2 = this._buffer.length();
            if (length2 == 0) {
                try {
                    i = fill();
                } catch (IOException e) {
                    iOException = e;
                    i = -1;
                }
                try {
                    LOG.debug("filled {}/{}", Integer.valueOf(i), Integer.valueOf(this._buffer.length()));
                    iOException = null;
                } catch (IOException e2) {
                    iOException = e2;
                    LOG.debug(toString(), iOException);
                    if (i <= 0) {
                    }
                    length = this._buffer.length();
                    byte[] array = this._buffer.array();
                    int i9 = this._state;
                    while (true) {
                        i3 = this._state;
                        if (i3 >= 0) {
                        }
                        b3 = 0;
                        i8 = 1;
                    }
                    i4 = this._responseStatus;
                    if (i4 <= 0) {
                    }
                    if (this._contentLength == -3) {
                    }
                    j = 0;
                    this._contentPosition = j;
                    this._eol = b2;
                    if (b2 == 13) {
                    }
                    long j3 = this._contentLength;
                    if (j3 > 2147483647L) {
                    }
                    if (i5 == -2) {
                    }
                    return 1;
                }
                if (i <= 0) {
                    i2 = 1;
                } else if (i < 0) {
                    this._persistent = false;
                    if (this._state > 0 && this._buffer.length() > 0 && !this._headResponse) {
                        Buffer buffer2 = this._buffer;
                        Buffer buffer3 = buffer2.get(buffer2.length());
                        this._contentPosition += buffer3.length();
                        this._contentView.update(buffer3);
                        this._handler.content(buffer3);
                    }
                    int i10 = this._state;
                    if (i10 != 0) {
                        if (i10 == 1) {
                            this._state = 0;
                            this._handler.messageComplete(this._contentPosition);
                        } else if (i10 != 7) {
                            this._state = 0;
                            if (!this._headResponse) {
                                this._handler.earlyEOF();
                            }
                            this._handler.messageComplete(this._contentPosition);
                        }
                        if (iOException == null) {
                            throw iOException;
                        }
                        if (!isComplete() && !isIdle()) {
                            throw new EofException();
                        }
                        return -1;
                    }
                    this._state = 0;
                    if (iOException == null) {
                    }
                } else {
                    i2 = 0;
                }
                length = this._buffer.length();
            } else {
                length = length2;
                i2 = 0;
            }
            byte[] array2 = this._buffer.array();
            int i92 = this._state;
            while (true) {
                i3 = this._state;
                if (i3 >= 0) {
                    int i11 = length - 1;
                    if (length > 0) {
                        if (i92 != i3) {
                            i2++;
                            i92 = i3;
                        }
                        b2 = this._buffer.get();
                        if (this._eol != 13) {
                            this._eol = b3;
                            switch (this._state) {
                                case -14:
                                    this._contentLength = -3L;
                                    this._cached = null;
                                    if (b2 > 32 || b2 < 0) {
                                        this._buffer.mark();
                                        this._state = -13;
                                        break;
                                    }
                                case -13:
                                    if (b2 == 32) {
                                        this._tok0.update(this._buffer.markIndex(), this._buffer.getIndex() - 1);
                                        this._responseStatus = HttpVersions.CACHE.get(this._tok0) == null ? -1 : 0;
                                        this._state = -12;
                                        break;
                                    } else if (b2 < 32 && b2 >= 0) {
                                        throw new HttpException(400);
                                    }
                                case -12:
                                    if (b2 <= 32 && b2 >= 0) {
                                        if (b2 < 32) {
                                            throw new HttpException(400);
                                        }
                                    }
                                    this._buffer.mark();
                                    if (this._responseStatus >= 0) {
                                        this._state = -11;
                                        this._responseStatus = b2 - 48;
                                    } else {
                                        this._state = -10;
                                    }
                                case -11:
                                    if (b2 == 32) {
                                        this._tok1.update(this._buffer.markIndex(), this._buffer.getIndex() - 1);
                                        this._state = -9;
                                        break;
                                    } else if (b2 >= 48 && b2 <= 57) {
                                        this._responseStatus = (this._responseStatus * 10) + (b2 - 48);
                                        break;
                                    } else if (b2 < 32 && b2 >= 0) {
                                        this._handler.startResponse(HttpMethods.CACHE.lookup(this._tok0), this._responseStatus, null);
                                        this._eol = b2;
                                        this._state = -5;
                                        View.CaseInsensitive caseInsensitive = this._tok0;
                                        caseInsensitive.setPutIndex(caseInsensitive.getIndex());
                                        View.CaseInsensitive caseInsensitive2 = this._tok1;
                                        caseInsensitive2.setPutIndex(caseInsensitive2.getIndex());
                                        this._multiLineValue = null;
                                        break;
                                    } else {
                                        this._state = -10;
                                        this._responseStatus = -1;
                                    }
                                    break;
                                case -10:
                                    if (b2 == 32) {
                                        this._tok1.update(this._buffer.markIndex(), this._buffer.getIndex() - 1);
                                        this._state = -9;
                                        break;
                                    } else if (b2 < 32 && b2 >= 0) {
                                        this._handler.startRequest(HttpMethods.CACHE.lookup(this._tok0), this._buffer.sliceFromMark(), null);
                                        this._persistent = false;
                                        this._state = 7;
                                        this._handler.headerComplete();
                                        this._handler.messageComplete(this._contentPosition);
                                        return 1;
                                    }
                                case -9:
                                    if (b2 <= 32 && b2 >= 0) {
                                        if (b2 < 32) {
                                            if (this._responseStatus > 0) {
                                                this._handler.startResponse(HttpMethods.CACHE.lookup(this._tok0), this._responseStatus, null);
                                                this._eol = b2;
                                                this._state = -5;
                                                View.CaseInsensitive caseInsensitive3 = this._tok0;
                                                caseInsensitive3.setPutIndex(caseInsensitive3.getIndex());
                                                View.CaseInsensitive caseInsensitive4 = this._tok1;
                                                caseInsensitive4.setPutIndex(caseInsensitive4.getIndex());
                                                this._multiLineValue = null;
                                            } else {
                                                this._handler.startRequest(HttpMethods.CACHE.lookup(this._tok0), this._tok1, null);
                                                this._persistent = false;
                                                this._state = 7;
                                                this._handler.headerComplete();
                                                this._handler.messageComplete(this._contentPosition);
                                                return 1;
                                            }
                                        }
                                    }
                                    this._buffer.mark();
                                    this._state = -6;
                                case -6:
                                    if (b2 == 13 || b2 == 10) {
                                        if (this._responseStatus > 0) {
                                            EventHandler eventHandler = this._handler;
                                            buffer = HttpVersions.CACHE.lookup(this._tok0);
                                            eventHandler.startResponse(buffer, this._responseStatus, this._buffer.sliceFromMark());
                                        } else {
                                            EventHandler eventHandler2 = this._handler;
                                            Buffer lookup = HttpMethods.CACHE.lookup(this._tok0);
                                            View.CaseInsensitive caseInsensitive5 = this._tok1;
                                            Buffer lookup2 = HttpVersions.CACHE.lookup(this._buffer.sliceFromMark());
                                            eventHandler2.startRequest(lookup, caseInsensitive5, lookup2);
                                            buffer = lookup2;
                                        }
                                        this._eol = b2;
                                        this._persistent = HttpVersions.CACHE.getOrdinal(buffer) >= 11;
                                        this._state = -5;
                                        View.CaseInsensitive caseInsensitive6 = this._tok0;
                                        caseInsensitive6.setPutIndex(caseInsensitive6.getIndex());
                                        View.CaseInsensitive caseInsensitive7 = this._tok1;
                                        caseInsensitive7.setPutIndex(caseInsensitive7.getIndex());
                                        this._multiLineValue = null;
                                        break;
                                    }
                                    break;
                                case -5:
                                    if (b2 == 9 || b2 == 32 || b2 == 58) {
                                        this._length = -1;
                                        this._state = -2;
                                    } else {
                                        if (this._cached != null || this._tok0.length() > 0 || this._tok1.length() > 0 || this._multiLineValue != null) {
                                            Buffer buffer4 = this._cached;
                                            if (buffer4 == null) {
                                                buffer4 = HttpHeaders.CACHE.lookup(this._tok0);
                                            }
                                            this._cached = null;
                                            String str = this._multiLineValue;
                                            Buffer byteArrayBuffer = str == null ? this._tok1 : new ByteArrayBuffer(str);
                                            int ordinal = HttpHeaders.CACHE.getOrdinal(buffer4);
                                            if (ordinal >= 0) {
                                                if (ordinal == i8) {
                                                    int ordinal2 = HttpHeaderValues.CACHE.getOrdinal(byteArrayBuffer);
                                                    if (ordinal2 == -1) {
                                                        for (String str2 : byteArrayBuffer.toString().split(",")) {
                                                            int ordinal3 = HttpHeaderValues.CACHE.getOrdinal(str2.trim());
                                                            if (ordinal3 == 1) {
                                                                this._persistent = false;
                                                            } else if (ordinal3 == 5) {
                                                                this._persistent = true;
                                                            }
                                                        }
                                                    } else if (ordinal2 == 1) {
                                                        this._persistent = false;
                                                    } else if (ordinal2 == 5) {
                                                        this._persistent = true;
                                                    }
                                                } else if (ordinal != 5) {
                                                    if (ordinal == 12 && this._contentLength != -2) {
                                                        try {
                                                            long j4 = BufferUtil.toLong(byteArrayBuffer);
                                                            this._contentLength = j4;
                                                            if (j4 <= 0) {
                                                                this._contentLength = 0L;
                                                            }
                                                        } catch (NumberFormatException e3) {
                                                            LOG.ignore(e3);
                                                            throw new HttpException(400);
                                                        }
                                                    }
                                                } else {
                                                    byteArrayBuffer = HttpHeaderValues.CACHE.lookup(byteArrayBuffer);
                                                    if (2 == HttpHeaderValues.CACHE.getOrdinal(byteArrayBuffer)) {
                                                        this._contentLength = -2L;
                                                    } else {
                                                        String buffer5 = byteArrayBuffer.toString("ISO-8859-1");
                                                        if (buffer5.endsWith(HttpHeaderValues.CHUNKED)) {
                                                            this._contentLength = -2L;
                                                        } else if (buffer5.indexOf(HttpHeaderValues.CHUNKED) >= 0) {
                                                            throw new HttpException(400, null);
                                                        }
                                                    }
                                                }
                                            }
                                            this._handler.parsedHeader(buffer4, byteArrayBuffer);
                                            View.CaseInsensitive caseInsensitive8 = this._tok0;
                                            caseInsensitive8.setPutIndex(caseInsensitive8.getIndex());
                                            View.CaseInsensitive caseInsensitive9 = this._tok1;
                                            caseInsensitive9.setPutIndex(caseInsensitive9.getIndex());
                                            this._multiLineValue = null;
                                        }
                                        this._buffer.setMarkIndex(-1);
                                        if (b2 != 13 && b2 != 10) {
                                            this._length = 1;
                                            this._buffer.mark();
                                            this._state = -4;
                                            if (array2 != null) {
                                                BufferCache.CachedBuffer best = HttpHeaders.CACHE.getBest(array2, this._buffer.markIndex(), i11 + 1);
                                                this._cached = best;
                                                if (best != null) {
                                                    this._length = best.length();
                                                    Buffer buffer6 = this._buffer;
                                                    buffer6.setGetIndex(buffer6.markIndex() + this._length);
                                                    length = this._buffer.length();
                                                    continue;
                                                    b3 = 0;
                                                    i8 = 1;
                                                }
                                            }
                                        }
                                    }
                                    break;
                                case -4:
                                    if (b2 != 9) {
                                        if (b2 == 10 || b2 == 13) {
                                            if (this._length > 0) {
                                                this._tok0.update(this._buffer.markIndex(), this._buffer.markIndex() + this._length);
                                            }
                                            this._eol = b2;
                                            this._state = -5;
                                        } else if (b2 != 32) {
                                            if (b2 == 58) {
                                                if (this._length > 0 && this._cached == null) {
                                                    this._tok0.update(this._buffer.markIndex(), this._buffer.markIndex() + this._length);
                                                }
                                                this._length = -1;
                                                this._state = -2;
                                            } else {
                                                this._cached = null;
                                                if (this._length == -1) {
                                                    this._buffer.mark();
                                                }
                                                this._length = this._buffer.getIndex() - this._buffer.markIndex();
                                                this._state = -3;
                                            }
                                        }
                                    }
                                    break;
                                case -3:
                                    if (b2 != 9) {
                                        if (b2 == 10 || b2 == 13) {
                                            if (this._length > 0) {
                                                this._tok0.update(this._buffer.markIndex(), this._buffer.markIndex() + this._length);
                                            }
                                            this._eol = b2;
                                            this._state = -5;
                                        } else if (b2 != 32) {
                                            if (b2 == 58) {
                                                if (this._length > 0 && this._cached == null) {
                                                    this._tok0.update(this._buffer.markIndex(), this._buffer.markIndex() + this._length);
                                                }
                                                this._length = -1;
                                                this._state = -2;
                                            } else {
                                                this._cached = null;
                                                this._length += i8;
                                            }
                                        }
                                    }
                                    this._state = -4;
                                    break;
                                case -2:
                                    if (b2 != 9) {
                                        if (b2 == 10 || b2 == 13) {
                                            if (this._length > 0) {
                                                if (this._tok1.length() == 0) {
                                                    this._tok1.update(this._buffer.markIndex(), this._buffer.markIndex() + this._length);
                                                } else {
                                                    if (this._multiLineValue == null) {
                                                        this._multiLineValue = this._tok1.toString("ISO-8859-1");
                                                    }
                                                    this._tok1.update(this._buffer.markIndex(), this._buffer.markIndex() + this._length);
                                                    this._multiLineValue += " " + this._tok1.toString("ISO-8859-1");
                                                }
                                            }
                                            this._eol = b2;
                                            this._state = -5;
                                        } else if (b2 != 32) {
                                            if (this._length == -1) {
                                                this._buffer.mark();
                                            }
                                            this._length = this._buffer.getIndex() - this._buffer.markIndex();
                                            this._state = -1;
                                        }
                                    }
                                case -1:
                                    if (b2 != 9) {
                                        if (b2 == 10 || b2 == 13) {
                                            if (this._length > 0) {
                                                if (this._tok1.length() == 0) {
                                                    this._tok1.update(this._buffer.markIndex(), this._buffer.markIndex() + this._length);
                                                } else {
                                                    if (this._multiLineValue == null) {
                                                        this._multiLineValue = this._tok1.toString("ISO-8859-1");
                                                    }
                                                    this._tok1.update(this._buffer.markIndex(), this._buffer.markIndex() + this._length);
                                                    this._multiLineValue += " " + this._tok1.toString("ISO-8859-1");
                                                }
                                            }
                                            this._eol = b2;
                                            this._state = -5;
                                        } else if (b2 != 32) {
                                            try {
                                                this._length += i8;
                                            } catch (HttpException e4) {
                                                httpException = e4;
                                                z = false;
                                                this._persistent = z;
                                                this._state = 7;
                                                throw httpException;
                                            }
                                        }
                                    }
                                    this._state = -2;
                            }
                        } else if (b2 == 10) {
                            this._eol = (byte) 10;
                        } else {
                            throw new HttpException(400);
                        }
                        length = i11;
                        b3 = 0;
                        i8 = 1;
                    }
                }
            }
            i4 = this._responseStatus;
            if (i4 <= 0 && (i4 == 304 || i4 == 204 || i4 < 200)) {
                this._contentLength = 0L;
            } else if (this._contentLength == -3) {
                if (i4 != 0 && i4 != 304 && i4 != 204 && i4 >= 200) {
                    this._contentLength = -1L;
                }
                j = 0;
                this._contentLength = 0L;
                this._contentPosition = j;
                this._eol = b2;
                if (b2 == 13 && this._buffer.hasContent() && this._buffer.peek() == 10) {
                    this._eol = this._buffer.get();
                }
                long j32 = this._contentLength;
                i5 = j32 > 2147483647L ? Integer.MAX_VALUE : (int) j32;
                if (i5 == -2) {
                    this._state = 3;
                    this._handler.headerComplete();
                } else if (i5 == -1) {
                    this._state = 1;
                    this._handler.headerComplete();
                } else if (i5 == 0) {
                    this._handler.headerComplete();
                    if (!this._persistent && ((i7 = this._responseStatus) < 100 || i7 >= 200)) {
                        i6 = 7;
                        this._state = i6;
                        this._handler.messageComplete(this._contentPosition);
                        return 1;
                    }
                    i6 = 0;
                    this._state = i6;
                    this._handler.messageComplete(this._contentPosition);
                    return 1;
                } else {
                    this._state = 2;
                    this._handler.headerComplete();
                }
                return 1;
            }
            j = 0;
            this._contentPosition = j;
            this._eol = b2;
            if (b2 == 13) {
                this._eol = this._buffer.get();
            }
            long j322 = this._contentLength;
            if (j322 > 2147483647L) {
            }
            if (i5 == -2) {
            }
            return 1;
        } catch (HttpException e5) {
            httpException = e5;
        }
    }

    protected int fill() throws IOException {
        Buffer buffer;
        Buffer buffer2;
        if (this._buffer == null) {
            this._buffer = getHeaderBuffer();
        }
        if (this._state > 0) {
            Buffer buffer3 = this._buffer;
            Buffer buffer4 = this._header;
            if (buffer3 == buffer4 && buffer4 != null && !buffer4.hasContent() && (buffer2 = this._body) != null && buffer2.hasContent()) {
                Buffer buffer5 = this._body;
                this._buffer = buffer5;
                return buffer5.length();
            }
        }
        Buffer buffer6 = this._buffer;
        Buffer buffer7 = this._header;
        if (buffer6 == buffer7 && this._state > 0 && buffer7.length() == 0 && ((this._forceContentBuffer || this._contentLength - this._contentPosition > this._header.capacity()) && ((buffer = this._body) != null || this._buffers != null))) {
            if (buffer == null) {
                this._body = this._buffers.getBuffer();
            }
            this._buffer = this._body;
        }
        if (this._endp != null) {
            Buffer buffer8 = this._buffer;
            if (buffer8 == this._body || this._state > 0) {
                buffer8.compact();
            }
            if (this._buffer.space() == 0) {
                LOG.warn("HttpParser Full for {} ", this._endp);
                this._buffer.clear();
                StringBuilder sb = new StringBuilder();
                sb.append("FULL ");
                sb.append(this._buffer == this._body ? TtmlNode.TAG_BODY : TtmlNode.TAG_HEAD);
                throw new HttpException(413, sb.toString());
            }
            try {
                return this._endp.fill(this._buffer);
            } catch (IOException e) {
                LOG.debug(e);
                if (!(e instanceof EofException)) {
                    throw new EofException(e);
                }
                throw e;
            }
        }
        return -1;
    }

    @Override // org.eclipse.jetty.http.Parser
    public void reset() {
        Buffer buffer;
        View view = this._contentView;
        view.setGetIndex(view.putIndex());
        this._state = this._persistent ? -14 : this._endp.isInputShutdown() ? 0 : 7;
        this._contentLength = -3L;
        this._contentPosition = 0L;
        this._length = 0;
        this._responseStatus = 0;
        if (this._eol == 13 && (buffer = this._buffer) != null && buffer.hasContent() && this._buffer.peek() == 10) {
            this._eol = this._buffer.get();
        }
        Buffer buffer2 = this._body;
        if (buffer2 != null && buffer2.hasContent()) {
            Buffer buffer3 = this._header;
            if (buffer3 == null) {
                getHeaderBuffer();
            } else {
                buffer3.setMarkIndex(-1);
                this._header.compact();
            }
            int space = this._header.space();
            if (space > this._body.length()) {
                space = this._body.length();
            }
            Buffer buffer4 = this._body;
            buffer4.peek(buffer4.getIndex(), space);
            Buffer buffer5 = this._body;
            buffer5.skip(this._header.put(buffer5.peek(buffer5.getIndex(), space)));
        }
        Buffer buffer6 = this._header;
        if (buffer6 != null) {
            buffer6.setMarkIndex(-1);
            this._header.compact();
        }
        Buffer buffer7 = this._body;
        if (buffer7 != null) {
            buffer7.setMarkIndex(-1);
        }
        this._buffer = this._header;
        returnBuffers();
    }

    @Override // org.eclipse.jetty.http.Parser
    public void returnBuffers() {
        Buffers buffers;
        Buffers buffers2;
        Buffer buffer = this._body;
        if (buffer != null && !buffer.hasContent() && this._body.markIndex() == -1 && (buffers2 = this._buffers) != null) {
            Buffer buffer2 = this._buffer;
            Buffer buffer3 = this._body;
            if (buffer2 == buffer3) {
                this._buffer = this._header;
            }
            if (buffers2 != null) {
                buffers2.returnBuffer(buffer3);
            }
            this._body = null;
        }
        Buffer buffer4 = this._header;
        if (buffer4 == null || buffer4.hasContent() || this._header.markIndex() != -1 || (buffers = this._buffers) == null) {
            return;
        }
        Buffer buffer5 = this._buffer;
        Buffer buffer6 = this._header;
        if (buffer5 == buffer6) {
            this._buffer = null;
        }
        buffers.returnBuffer(buffer6);
        this._header = null;
    }

    public void setState(int i) {
        this._state = i;
        this._contentLength = -3L;
    }

    public String toString(Buffer buffer) {
        return "state=" + this._state + " length=" + this._length + " buf=" + buffer.hashCode();
    }

    public String toString() {
        return String.format("%s{s=%d,l=%d,c=%d}", getClass().getSimpleName(), Integer.valueOf(this._state), Integer.valueOf(this._length), Long.valueOf(this._contentLength));
    }

    public Buffer getHeaderBuffer() {
        if (this._header == null) {
            Buffer header = this._buffers.getHeader();
            this._header = header;
            this._tok0.update(header);
            this._tok1.update(this._header);
        }
        return this._header;
    }

    public Buffer getBodyBuffer() {
        return this._body;
    }

    public void setForceContentBuffer(boolean z) {
        this._forceContentBuffer = z;
    }

    public Buffer blockForContent(long j) throws IOException {
        EndPoint endPoint;
        if (this._contentView.length() > 0) {
            return this._contentView;
        }
        if (getState() <= 0 || isState(7)) {
            return null;
        }
        try {
            parseNext();
            while (this._contentView.length() == 0 && !isState(0) && !isState(7) && (endPoint = this._endp) != null && endPoint.isOpen()) {
                if (!this._endp.isBlocking()) {
                    if (parseNext() <= 0) {
                        if (!this._endp.blockReadable(j)) {
                            this._endp.close();
                            throw new EofException("timeout");
                        }
                    }
                }
                parseNext();
            }
            if (this._contentView.length() <= 0) {
                return null;
            }
            return this._contentView;
        } catch (IOException e) {
            this._endp.close();
            throw e;
        }
    }

    public int available() throws IOException {
        View view = this._contentView;
        if (view != null && view.length() > 0) {
            return this._contentView.length();
        }
        if (this._endp.isBlocking()) {
            if (this._state <= 0) {
                return 0;
            }
            EndPoint endPoint = this._endp;
            return (!(endPoint instanceof StreamEndPoint) || ((StreamEndPoint) endPoint).getInputStream().available() <= 0) ? 0 : 1;
        }
        parseNext();
        View view2 = this._contentView;
        if (view2 != null) {
            return view2.length();
        }
        return 0;
    }
}
