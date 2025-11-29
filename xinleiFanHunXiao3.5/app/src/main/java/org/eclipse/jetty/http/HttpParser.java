package org.eclipse.jetty.http;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.seven.movie.commonres.utils.CommonUtils;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.IOException;
import org.eclipse.jetty.p144io.Buffer;
import org.eclipse.jetty.p144io.BufferCache;
import org.eclipse.jetty.p144io.BufferUtil;
import org.eclipse.jetty.p144io.Buffers;
import org.eclipse.jetty.p144io.ByteArrayBuffer;
import org.eclipse.jetty.p144io.EndPoint;
import org.eclipse.jetty.p144io.EofException;
import org.eclipse.jetty.p144io.View;
import org.eclipse.jetty.p144io.bio.StreamEndPoint;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

/* loaded from: classes12.dex */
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

    /* loaded from: classes12.dex */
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
        this._tok0 = new View.CaseInsensitive(this._header);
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
        if (!this._persistent) {
            int i = this._state;
            if (i == 0 || i == -14) {
                this._state = 7;
            }
        }
    }

    public void parse() throws IOException {
        if (this._state == 0) {
            reset();
        }
        if (this._state == -14) {
            while (this._state != 0 && parseNext() >= 0) {
            }
            return;
        }
        throw new IllegalStateException("!START");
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
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:224:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x043d A[Catch: HttpException -> 0x09ad, TryCatch #4 {HttpException -> 0x09ad, blocks: (B:81:0x013c, B:82:0x0142, B:84:0x0146, B:86:0x014e, B:87:0x0163, B:89:0x0167, B:90:0x0171, B:91:0x01a5, B:92:0x01aa, B:97:0x01b5, B:99:0x01b9, B:100:0x01be, B:101:0x01d1, B:103:0x01d5, B:105:0x01dd, B:106:0x01f2, B:108:0x01f6, B:109:0x0200, B:110:0x0234, B:117:0x0246, B:118:0x0250, B:120:0x0254, B:122:0x0258, B:123:0x026c, B:124:0x0272, B:126:0x0276, B:127:0x028a, B:128:0x0290, B:135:0x02a1, B:137:0x02a8, B:138:0x02ad, B:139:0x02c1, B:141:0x02c5, B:143:0x02c9, B:144:0x02dd, B:145:0x02e3, B:147:0x02e7, B:148:0x02fb, B:153:0x0309, B:155:0x030d, B:157:0x0315, B:159:0x031d, B:163:0x0326, B:165:0x032a, B:167:0x032e, B:168:0x0337, B:170:0x033d, B:171:0x0340, B:172:0x0347, B:180:0x035a, B:183:0x0362, B:184:0x0368, B:186:0x0372, B:188:0x0377, B:189:0x0384, B:190:0x0385, B:192:0x0396, B:193:0x039c, B:195:0x03aa, B:196:0x03af, B:199:0x03b8, B:200:0x03c0, B:201:0x03c1, B:207:0x03d1, B:210:0x03d8, B:212:0x03e6, B:217:0x03f8, B:218:0x03fb, B:219:0x03fe, B:221:0x0405, B:222:0x0423, B:227:0x0431, B:229:0x043d, B:231:0x0451, B:232:0x0470, B:234:0x0474, B:236:0x047a, B:238:0x0480, B:240:0x0486, B:241:0x048b, B:243:0x0493, B:245:0x0497, B:247:0x049d, B:249:0x04a3, B:252:0x04aa, B:253:0x04af, B:255:0x04b6, B:257:0x04be, B:259:0x04c6, B:261:0x04d0, B:262:0x04d8, B:265:0x04e5, B:270:0x04ef, B:271:0x04f8, B:273:0x0501, B:275:0x0507, B:280:0x0511, B:282:0x051b, B:283:0x0523, B:285:0x052c, B:290:0x053a, B:292:0x053e, B:293:0x0554, B:294:0x0570, B:298:0x057f, B:304:0x05a6, B:306:0x05aa, B:307:0x05d9, B:309:0x05fc, B:312:0x0609, B:315:0x0625, B:319:0x064f, B:324:0x066f, B:327:0x0680, B:328:0x06ae, B:335:0x06c0, B:336:0x06c7, B:337:0x06c8, B:339:0x06d1, B:340:0x06db, B:343:0x06e4, B:347:0x0703, B:353:0x0715, B:354:0x071c, B:355:0x071d, B:358:0x0729, B:361:0x0735, B:363:0x0739, B:365:0x073d, B:367:0x0741, B:369:0x0747, B:374:0x0751, B:375:0x075a, B:376:0x0762, B:379:0x0768, B:381:0x076c, B:382:0x0770, B:384:0x0774, B:386:0x077e, B:387:0x078d, B:388:0x0792, B:392:0x079e, B:394:0x07a7, B:395:0x07af, B:397:0x07b7, B:401:0x07c6, B:402:0x07d1, B:403:0x07d7, B:405:0x07df, B:408:0x07e6, B:410:0x080a, B:416:0x081c, B:418:0x0822, B:420:0x0826, B:422:0x082e, B:424:0x0838, B:425:0x0840, B:429:0x0847, B:431:0x0851, B:432:0x0855, B:445:0x0872, B:450:0x0885, B:455:0x089a, B:456:0x08a7, B:457:0x08bd, B:458:0x08be, B:459:0x08c5, B:461:0x08cd, B:463:0x08d1, B:465:0x08d9, B:467:0x08e3, B:468:0x08eb, B:472:0x08f2, B:474:0x08fc, B:475:0x0901, B:480:0x0913, B:484:0x0920, B:485:0x0924, B:486:0x092e, B:488:0x0939, B:492:0x0940, B:494:0x094a, B:496:0x094f, B:497:0x0950, B:499:0x0972, B:503:0x0979, B:505:0x0983, B:507:0x09a4), top: B:522:0x013c, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0474 A[Catch: HttpException -> 0x09ad, TryCatch #4 {HttpException -> 0x09ad, blocks: (B:81:0x013c, B:82:0x0142, B:84:0x0146, B:86:0x014e, B:87:0x0163, B:89:0x0167, B:90:0x0171, B:91:0x01a5, B:92:0x01aa, B:97:0x01b5, B:99:0x01b9, B:100:0x01be, B:101:0x01d1, B:103:0x01d5, B:105:0x01dd, B:106:0x01f2, B:108:0x01f6, B:109:0x0200, B:110:0x0234, B:117:0x0246, B:118:0x0250, B:120:0x0254, B:122:0x0258, B:123:0x026c, B:124:0x0272, B:126:0x0276, B:127:0x028a, B:128:0x0290, B:135:0x02a1, B:137:0x02a8, B:138:0x02ad, B:139:0x02c1, B:141:0x02c5, B:143:0x02c9, B:144:0x02dd, B:145:0x02e3, B:147:0x02e7, B:148:0x02fb, B:153:0x0309, B:155:0x030d, B:157:0x0315, B:159:0x031d, B:163:0x0326, B:165:0x032a, B:167:0x032e, B:168:0x0337, B:170:0x033d, B:171:0x0340, B:172:0x0347, B:180:0x035a, B:183:0x0362, B:184:0x0368, B:186:0x0372, B:188:0x0377, B:189:0x0384, B:190:0x0385, B:192:0x0396, B:193:0x039c, B:195:0x03aa, B:196:0x03af, B:199:0x03b8, B:200:0x03c0, B:201:0x03c1, B:207:0x03d1, B:210:0x03d8, B:212:0x03e6, B:217:0x03f8, B:218:0x03fb, B:219:0x03fe, B:221:0x0405, B:222:0x0423, B:227:0x0431, B:229:0x043d, B:231:0x0451, B:232:0x0470, B:234:0x0474, B:236:0x047a, B:238:0x0480, B:240:0x0486, B:241:0x048b, B:243:0x0493, B:245:0x0497, B:247:0x049d, B:249:0x04a3, B:252:0x04aa, B:253:0x04af, B:255:0x04b6, B:257:0x04be, B:259:0x04c6, B:261:0x04d0, B:262:0x04d8, B:265:0x04e5, B:270:0x04ef, B:271:0x04f8, B:273:0x0501, B:275:0x0507, B:280:0x0511, B:282:0x051b, B:283:0x0523, B:285:0x052c, B:290:0x053a, B:292:0x053e, B:293:0x0554, B:294:0x0570, B:298:0x057f, B:304:0x05a6, B:306:0x05aa, B:307:0x05d9, B:309:0x05fc, B:312:0x0609, B:315:0x0625, B:319:0x064f, B:324:0x066f, B:327:0x0680, B:328:0x06ae, B:335:0x06c0, B:336:0x06c7, B:337:0x06c8, B:339:0x06d1, B:340:0x06db, B:343:0x06e4, B:347:0x0703, B:353:0x0715, B:354:0x071c, B:355:0x071d, B:358:0x0729, B:361:0x0735, B:363:0x0739, B:365:0x073d, B:367:0x0741, B:369:0x0747, B:374:0x0751, B:375:0x075a, B:376:0x0762, B:379:0x0768, B:381:0x076c, B:382:0x0770, B:384:0x0774, B:386:0x077e, B:387:0x078d, B:388:0x0792, B:392:0x079e, B:394:0x07a7, B:395:0x07af, B:397:0x07b7, B:401:0x07c6, B:402:0x07d1, B:403:0x07d7, B:405:0x07df, B:408:0x07e6, B:410:0x080a, B:416:0x081c, B:418:0x0822, B:420:0x0826, B:422:0x082e, B:424:0x0838, B:425:0x0840, B:429:0x0847, B:431:0x0851, B:432:0x0855, B:445:0x0872, B:450:0x0885, B:455:0x089a, B:456:0x08a7, B:457:0x08bd, B:458:0x08be, B:459:0x08c5, B:461:0x08cd, B:463:0x08d1, B:465:0x08d9, B:467:0x08e3, B:468:0x08eb, B:472:0x08f2, B:474:0x08fc, B:475:0x0901, B:480:0x0913, B:484:0x0920, B:485:0x0924, B:486:0x092e, B:488:0x0939, B:492:0x0940, B:494:0x094a, B:496:0x094f, B:497:0x0950, B:499:0x0972, B:503:0x0979, B:505:0x0983, B:507:0x09a4), top: B:522:0x013c, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0493 A[Catch: HttpException -> 0x09ad, TryCatch #4 {HttpException -> 0x09ad, blocks: (B:81:0x013c, B:82:0x0142, B:84:0x0146, B:86:0x014e, B:87:0x0163, B:89:0x0167, B:90:0x0171, B:91:0x01a5, B:92:0x01aa, B:97:0x01b5, B:99:0x01b9, B:100:0x01be, B:101:0x01d1, B:103:0x01d5, B:105:0x01dd, B:106:0x01f2, B:108:0x01f6, B:109:0x0200, B:110:0x0234, B:117:0x0246, B:118:0x0250, B:120:0x0254, B:122:0x0258, B:123:0x026c, B:124:0x0272, B:126:0x0276, B:127:0x028a, B:128:0x0290, B:135:0x02a1, B:137:0x02a8, B:138:0x02ad, B:139:0x02c1, B:141:0x02c5, B:143:0x02c9, B:144:0x02dd, B:145:0x02e3, B:147:0x02e7, B:148:0x02fb, B:153:0x0309, B:155:0x030d, B:157:0x0315, B:159:0x031d, B:163:0x0326, B:165:0x032a, B:167:0x032e, B:168:0x0337, B:170:0x033d, B:171:0x0340, B:172:0x0347, B:180:0x035a, B:183:0x0362, B:184:0x0368, B:186:0x0372, B:188:0x0377, B:189:0x0384, B:190:0x0385, B:192:0x0396, B:193:0x039c, B:195:0x03aa, B:196:0x03af, B:199:0x03b8, B:200:0x03c0, B:201:0x03c1, B:207:0x03d1, B:210:0x03d8, B:212:0x03e6, B:217:0x03f8, B:218:0x03fb, B:219:0x03fe, B:221:0x0405, B:222:0x0423, B:227:0x0431, B:229:0x043d, B:231:0x0451, B:232:0x0470, B:234:0x0474, B:236:0x047a, B:238:0x0480, B:240:0x0486, B:241:0x048b, B:243:0x0493, B:245:0x0497, B:247:0x049d, B:249:0x04a3, B:252:0x04aa, B:253:0x04af, B:255:0x04b6, B:257:0x04be, B:259:0x04c6, B:261:0x04d0, B:262:0x04d8, B:265:0x04e5, B:270:0x04ef, B:271:0x04f8, B:273:0x0501, B:275:0x0507, B:280:0x0511, B:282:0x051b, B:283:0x0523, B:285:0x052c, B:290:0x053a, B:292:0x053e, B:293:0x0554, B:294:0x0570, B:298:0x057f, B:304:0x05a6, B:306:0x05aa, B:307:0x05d9, B:309:0x05fc, B:312:0x0609, B:315:0x0625, B:319:0x064f, B:324:0x066f, B:327:0x0680, B:328:0x06ae, B:335:0x06c0, B:336:0x06c7, B:337:0x06c8, B:339:0x06d1, B:340:0x06db, B:343:0x06e4, B:347:0x0703, B:353:0x0715, B:354:0x071c, B:355:0x071d, B:358:0x0729, B:361:0x0735, B:363:0x0739, B:365:0x073d, B:367:0x0741, B:369:0x0747, B:374:0x0751, B:375:0x075a, B:376:0x0762, B:379:0x0768, B:381:0x076c, B:382:0x0770, B:384:0x0774, B:386:0x077e, B:387:0x078d, B:388:0x0792, B:392:0x079e, B:394:0x07a7, B:395:0x07af, B:397:0x07b7, B:401:0x07c6, B:402:0x07d1, B:403:0x07d7, B:405:0x07df, B:408:0x07e6, B:410:0x080a, B:416:0x081c, B:418:0x0822, B:420:0x0826, B:422:0x082e, B:424:0x0838, B:425:0x0840, B:429:0x0847, B:431:0x0851, B:432:0x0855, B:445:0x0872, B:450:0x0885, B:455:0x089a, B:456:0x08a7, B:457:0x08bd, B:458:0x08be, B:459:0x08c5, B:461:0x08cd, B:463:0x08d1, B:465:0x08d9, B:467:0x08e3, B:468:0x08eb, B:472:0x08f2, B:474:0x08fc, B:475:0x0901, B:480:0x0913, B:484:0x0920, B:485:0x0924, B:486:0x092e, B:488:0x0939, B:492:0x0940, B:494:0x094a, B:496:0x094f, B:497:0x0950, B:499:0x0972, B:503:0x0979, B:505:0x0983, B:507:0x09a4), top: B:522:0x013c, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:257:0x04be A[Catch: HttpException -> 0x09ad, TryCatch #4 {HttpException -> 0x09ad, blocks: (B:81:0x013c, B:82:0x0142, B:84:0x0146, B:86:0x014e, B:87:0x0163, B:89:0x0167, B:90:0x0171, B:91:0x01a5, B:92:0x01aa, B:97:0x01b5, B:99:0x01b9, B:100:0x01be, B:101:0x01d1, B:103:0x01d5, B:105:0x01dd, B:106:0x01f2, B:108:0x01f6, B:109:0x0200, B:110:0x0234, B:117:0x0246, B:118:0x0250, B:120:0x0254, B:122:0x0258, B:123:0x026c, B:124:0x0272, B:126:0x0276, B:127:0x028a, B:128:0x0290, B:135:0x02a1, B:137:0x02a8, B:138:0x02ad, B:139:0x02c1, B:141:0x02c5, B:143:0x02c9, B:144:0x02dd, B:145:0x02e3, B:147:0x02e7, B:148:0x02fb, B:153:0x0309, B:155:0x030d, B:157:0x0315, B:159:0x031d, B:163:0x0326, B:165:0x032a, B:167:0x032e, B:168:0x0337, B:170:0x033d, B:171:0x0340, B:172:0x0347, B:180:0x035a, B:183:0x0362, B:184:0x0368, B:186:0x0372, B:188:0x0377, B:189:0x0384, B:190:0x0385, B:192:0x0396, B:193:0x039c, B:195:0x03aa, B:196:0x03af, B:199:0x03b8, B:200:0x03c0, B:201:0x03c1, B:207:0x03d1, B:210:0x03d8, B:212:0x03e6, B:217:0x03f8, B:218:0x03fb, B:219:0x03fe, B:221:0x0405, B:222:0x0423, B:227:0x0431, B:229:0x043d, B:231:0x0451, B:232:0x0470, B:234:0x0474, B:236:0x047a, B:238:0x0480, B:240:0x0486, B:241:0x048b, B:243:0x0493, B:245:0x0497, B:247:0x049d, B:249:0x04a3, B:252:0x04aa, B:253:0x04af, B:255:0x04b6, B:257:0x04be, B:259:0x04c6, B:261:0x04d0, B:262:0x04d8, B:265:0x04e5, B:270:0x04ef, B:271:0x04f8, B:273:0x0501, B:275:0x0507, B:280:0x0511, B:282:0x051b, B:283:0x0523, B:285:0x052c, B:290:0x053a, B:292:0x053e, B:293:0x0554, B:294:0x0570, B:298:0x057f, B:304:0x05a6, B:306:0x05aa, B:307:0x05d9, B:309:0x05fc, B:312:0x0609, B:315:0x0625, B:319:0x064f, B:324:0x066f, B:327:0x0680, B:328:0x06ae, B:335:0x06c0, B:336:0x06c7, B:337:0x06c8, B:339:0x06d1, B:340:0x06db, B:343:0x06e4, B:347:0x0703, B:353:0x0715, B:354:0x071c, B:355:0x071d, B:358:0x0729, B:361:0x0735, B:363:0x0739, B:365:0x073d, B:367:0x0741, B:369:0x0747, B:374:0x0751, B:375:0x075a, B:376:0x0762, B:379:0x0768, B:381:0x076c, B:382:0x0770, B:384:0x0774, B:386:0x077e, B:387:0x078d, B:388:0x0792, B:392:0x079e, B:394:0x07a7, B:395:0x07af, B:397:0x07b7, B:401:0x07c6, B:402:0x07d1, B:403:0x07d7, B:405:0x07df, B:408:0x07e6, B:410:0x080a, B:416:0x081c, B:418:0x0822, B:420:0x0826, B:422:0x082e, B:424:0x0838, B:425:0x0840, B:429:0x0847, B:431:0x0851, B:432:0x0855, B:445:0x0872, B:450:0x0885, B:455:0x089a, B:456:0x08a7, B:457:0x08bd, B:458:0x08be, B:459:0x08c5, B:461:0x08cd, B:463:0x08d1, B:465:0x08d9, B:467:0x08e3, B:468:0x08eb, B:472:0x08f2, B:474:0x08fc, B:475:0x0901, B:480:0x0913, B:484:0x0920, B:485:0x0924, B:486:0x092e, B:488:0x0939, B:492:0x0940, B:494:0x094a, B:496:0x094f, B:497:0x0950, B:499:0x0972, B:503:0x0979, B:505:0x0983, B:507:0x09a4), top: B:522:0x013c, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x04e5 A[Catch: HttpException -> 0x09ad, TryCatch #4 {HttpException -> 0x09ad, blocks: (B:81:0x013c, B:82:0x0142, B:84:0x0146, B:86:0x014e, B:87:0x0163, B:89:0x0167, B:90:0x0171, B:91:0x01a5, B:92:0x01aa, B:97:0x01b5, B:99:0x01b9, B:100:0x01be, B:101:0x01d1, B:103:0x01d5, B:105:0x01dd, B:106:0x01f2, B:108:0x01f6, B:109:0x0200, B:110:0x0234, B:117:0x0246, B:118:0x0250, B:120:0x0254, B:122:0x0258, B:123:0x026c, B:124:0x0272, B:126:0x0276, B:127:0x028a, B:128:0x0290, B:135:0x02a1, B:137:0x02a8, B:138:0x02ad, B:139:0x02c1, B:141:0x02c5, B:143:0x02c9, B:144:0x02dd, B:145:0x02e3, B:147:0x02e7, B:148:0x02fb, B:153:0x0309, B:155:0x030d, B:157:0x0315, B:159:0x031d, B:163:0x0326, B:165:0x032a, B:167:0x032e, B:168:0x0337, B:170:0x033d, B:171:0x0340, B:172:0x0347, B:180:0x035a, B:183:0x0362, B:184:0x0368, B:186:0x0372, B:188:0x0377, B:189:0x0384, B:190:0x0385, B:192:0x0396, B:193:0x039c, B:195:0x03aa, B:196:0x03af, B:199:0x03b8, B:200:0x03c0, B:201:0x03c1, B:207:0x03d1, B:210:0x03d8, B:212:0x03e6, B:217:0x03f8, B:218:0x03fb, B:219:0x03fe, B:221:0x0405, B:222:0x0423, B:227:0x0431, B:229:0x043d, B:231:0x0451, B:232:0x0470, B:234:0x0474, B:236:0x047a, B:238:0x0480, B:240:0x0486, B:241:0x048b, B:243:0x0493, B:245:0x0497, B:247:0x049d, B:249:0x04a3, B:252:0x04aa, B:253:0x04af, B:255:0x04b6, B:257:0x04be, B:259:0x04c6, B:261:0x04d0, B:262:0x04d8, B:265:0x04e5, B:270:0x04ef, B:271:0x04f8, B:273:0x0501, B:275:0x0507, B:280:0x0511, B:282:0x051b, B:283:0x0523, B:285:0x052c, B:290:0x053a, B:292:0x053e, B:293:0x0554, B:294:0x0570, B:298:0x057f, B:304:0x05a6, B:306:0x05aa, B:307:0x05d9, B:309:0x05fc, B:312:0x0609, B:315:0x0625, B:319:0x064f, B:324:0x066f, B:327:0x0680, B:328:0x06ae, B:335:0x06c0, B:336:0x06c7, B:337:0x06c8, B:339:0x06d1, B:340:0x06db, B:343:0x06e4, B:347:0x0703, B:353:0x0715, B:354:0x071c, B:355:0x071d, B:358:0x0729, B:361:0x0735, B:363:0x0739, B:365:0x073d, B:367:0x0741, B:369:0x0747, B:374:0x0751, B:375:0x075a, B:376:0x0762, B:379:0x0768, B:381:0x076c, B:382:0x0770, B:384:0x0774, B:386:0x077e, B:387:0x078d, B:388:0x0792, B:392:0x079e, B:394:0x07a7, B:395:0x07af, B:397:0x07b7, B:401:0x07c6, B:402:0x07d1, B:403:0x07d7, B:405:0x07df, B:408:0x07e6, B:410:0x080a, B:416:0x081c, B:418:0x0822, B:420:0x0826, B:422:0x082e, B:424:0x0838, B:425:0x0840, B:429:0x0847, B:431:0x0851, B:432:0x0855, B:445:0x0872, B:450:0x0885, B:455:0x089a, B:456:0x08a7, B:457:0x08bd, B:458:0x08be, B:459:0x08c5, B:461:0x08cd, B:463:0x08d1, B:465:0x08d9, B:467:0x08e3, B:468:0x08eb, B:472:0x08f2, B:474:0x08fc, B:475:0x0901, B:480:0x0913, B:484:0x0920, B:485:0x0924, B:486:0x092e, B:488:0x0939, B:492:0x0940, B:494:0x094a, B:496:0x094f, B:497:0x0950, B:499:0x0972, B:503:0x0979, B:505:0x0983, B:507:0x09a4), top: B:522:0x013c, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:268:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0523 A[Catch: HttpException -> 0x09ad, TryCatch #4 {HttpException -> 0x09ad, blocks: (B:81:0x013c, B:82:0x0142, B:84:0x0146, B:86:0x014e, B:87:0x0163, B:89:0x0167, B:90:0x0171, B:91:0x01a5, B:92:0x01aa, B:97:0x01b5, B:99:0x01b9, B:100:0x01be, B:101:0x01d1, B:103:0x01d5, B:105:0x01dd, B:106:0x01f2, B:108:0x01f6, B:109:0x0200, B:110:0x0234, B:117:0x0246, B:118:0x0250, B:120:0x0254, B:122:0x0258, B:123:0x026c, B:124:0x0272, B:126:0x0276, B:127:0x028a, B:128:0x0290, B:135:0x02a1, B:137:0x02a8, B:138:0x02ad, B:139:0x02c1, B:141:0x02c5, B:143:0x02c9, B:144:0x02dd, B:145:0x02e3, B:147:0x02e7, B:148:0x02fb, B:153:0x0309, B:155:0x030d, B:157:0x0315, B:159:0x031d, B:163:0x0326, B:165:0x032a, B:167:0x032e, B:168:0x0337, B:170:0x033d, B:171:0x0340, B:172:0x0347, B:180:0x035a, B:183:0x0362, B:184:0x0368, B:186:0x0372, B:188:0x0377, B:189:0x0384, B:190:0x0385, B:192:0x0396, B:193:0x039c, B:195:0x03aa, B:196:0x03af, B:199:0x03b8, B:200:0x03c0, B:201:0x03c1, B:207:0x03d1, B:210:0x03d8, B:212:0x03e6, B:217:0x03f8, B:218:0x03fb, B:219:0x03fe, B:221:0x0405, B:222:0x0423, B:227:0x0431, B:229:0x043d, B:231:0x0451, B:232:0x0470, B:234:0x0474, B:236:0x047a, B:238:0x0480, B:240:0x0486, B:241:0x048b, B:243:0x0493, B:245:0x0497, B:247:0x049d, B:249:0x04a3, B:252:0x04aa, B:253:0x04af, B:255:0x04b6, B:257:0x04be, B:259:0x04c6, B:261:0x04d0, B:262:0x04d8, B:265:0x04e5, B:270:0x04ef, B:271:0x04f8, B:273:0x0501, B:275:0x0507, B:280:0x0511, B:282:0x051b, B:283:0x0523, B:285:0x052c, B:290:0x053a, B:292:0x053e, B:293:0x0554, B:294:0x0570, B:298:0x057f, B:304:0x05a6, B:306:0x05aa, B:307:0x05d9, B:309:0x05fc, B:312:0x0609, B:315:0x0625, B:319:0x064f, B:324:0x066f, B:327:0x0680, B:328:0x06ae, B:335:0x06c0, B:336:0x06c7, B:337:0x06c8, B:339:0x06d1, B:340:0x06db, B:343:0x06e4, B:347:0x0703, B:353:0x0715, B:354:0x071c, B:355:0x071d, B:358:0x0729, B:361:0x0735, B:363:0x0739, B:365:0x073d, B:367:0x0741, B:369:0x0747, B:374:0x0751, B:375:0x075a, B:376:0x0762, B:379:0x0768, B:381:0x076c, B:382:0x0770, B:384:0x0774, B:386:0x077e, B:387:0x078d, B:388:0x0792, B:392:0x079e, B:394:0x07a7, B:395:0x07af, B:397:0x07b7, B:401:0x07c6, B:402:0x07d1, B:403:0x07d7, B:405:0x07df, B:408:0x07e6, B:410:0x080a, B:416:0x081c, B:418:0x0822, B:420:0x0826, B:422:0x082e, B:424:0x0838, B:425:0x0840, B:429:0x0847, B:431:0x0851, B:432:0x0855, B:445:0x0872, B:450:0x0885, B:455:0x089a, B:456:0x08a7, B:457:0x08bd, B:458:0x08be, B:459:0x08c5, B:461:0x08cd, B:463:0x08d1, B:465:0x08d9, B:467:0x08e3, B:468:0x08eb, B:472:0x08f2, B:474:0x08fc, B:475:0x0901, B:480:0x0913, B:484:0x0920, B:485:0x0924, B:486:0x092e, B:488:0x0939, B:492:0x0940, B:494:0x094a, B:496:0x094f, B:497:0x0950, B:499:0x0972, B:503:0x0979, B:505:0x0983, B:507:0x09a4), top: B:522:0x013c, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0739 A[Catch: HttpException -> 0x09ad, TryCatch #4 {HttpException -> 0x09ad, blocks: (B:81:0x013c, B:82:0x0142, B:84:0x0146, B:86:0x014e, B:87:0x0163, B:89:0x0167, B:90:0x0171, B:91:0x01a5, B:92:0x01aa, B:97:0x01b5, B:99:0x01b9, B:100:0x01be, B:101:0x01d1, B:103:0x01d5, B:105:0x01dd, B:106:0x01f2, B:108:0x01f6, B:109:0x0200, B:110:0x0234, B:117:0x0246, B:118:0x0250, B:120:0x0254, B:122:0x0258, B:123:0x026c, B:124:0x0272, B:126:0x0276, B:127:0x028a, B:128:0x0290, B:135:0x02a1, B:137:0x02a8, B:138:0x02ad, B:139:0x02c1, B:141:0x02c5, B:143:0x02c9, B:144:0x02dd, B:145:0x02e3, B:147:0x02e7, B:148:0x02fb, B:153:0x0309, B:155:0x030d, B:157:0x0315, B:159:0x031d, B:163:0x0326, B:165:0x032a, B:167:0x032e, B:168:0x0337, B:170:0x033d, B:171:0x0340, B:172:0x0347, B:180:0x035a, B:183:0x0362, B:184:0x0368, B:186:0x0372, B:188:0x0377, B:189:0x0384, B:190:0x0385, B:192:0x0396, B:193:0x039c, B:195:0x03aa, B:196:0x03af, B:199:0x03b8, B:200:0x03c0, B:201:0x03c1, B:207:0x03d1, B:210:0x03d8, B:212:0x03e6, B:217:0x03f8, B:218:0x03fb, B:219:0x03fe, B:221:0x0405, B:222:0x0423, B:227:0x0431, B:229:0x043d, B:231:0x0451, B:232:0x0470, B:234:0x0474, B:236:0x047a, B:238:0x0480, B:240:0x0486, B:241:0x048b, B:243:0x0493, B:245:0x0497, B:247:0x049d, B:249:0x04a3, B:252:0x04aa, B:253:0x04af, B:255:0x04b6, B:257:0x04be, B:259:0x04c6, B:261:0x04d0, B:262:0x04d8, B:265:0x04e5, B:270:0x04ef, B:271:0x04f8, B:273:0x0501, B:275:0x0507, B:280:0x0511, B:282:0x051b, B:283:0x0523, B:285:0x052c, B:290:0x053a, B:292:0x053e, B:293:0x0554, B:294:0x0570, B:298:0x057f, B:304:0x05a6, B:306:0x05aa, B:307:0x05d9, B:309:0x05fc, B:312:0x0609, B:315:0x0625, B:319:0x064f, B:324:0x066f, B:327:0x0680, B:328:0x06ae, B:335:0x06c0, B:336:0x06c7, B:337:0x06c8, B:339:0x06d1, B:340:0x06db, B:343:0x06e4, B:347:0x0703, B:353:0x0715, B:354:0x071c, B:355:0x071d, B:358:0x0729, B:361:0x0735, B:363:0x0739, B:365:0x073d, B:367:0x0741, B:369:0x0747, B:374:0x0751, B:375:0x075a, B:376:0x0762, B:379:0x0768, B:381:0x076c, B:382:0x0770, B:384:0x0774, B:386:0x077e, B:387:0x078d, B:388:0x0792, B:392:0x079e, B:394:0x07a7, B:395:0x07af, B:397:0x07b7, B:401:0x07c6, B:402:0x07d1, B:403:0x07d7, B:405:0x07df, B:408:0x07e6, B:410:0x080a, B:416:0x081c, B:418:0x0822, B:420:0x0826, B:422:0x082e, B:424:0x0838, B:425:0x0840, B:429:0x0847, B:431:0x0851, B:432:0x0855, B:445:0x0872, B:450:0x0885, B:455:0x089a, B:456:0x08a7, B:457:0x08bd, B:458:0x08be, B:459:0x08c5, B:461:0x08cd, B:463:0x08d1, B:465:0x08d9, B:467:0x08e3, B:468:0x08eb, B:472:0x08f2, B:474:0x08fc, B:475:0x0901, B:480:0x0913, B:484:0x0920, B:485:0x0924, B:486:0x092e, B:488:0x0939, B:492:0x0940, B:494:0x094a, B:496:0x094f, B:497:0x0950, B:499:0x0972, B:503:0x0979, B:505:0x0983, B:507:0x09a4), top: B:522:0x013c, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0766 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:381:0x076c A[Catch: HttpException -> 0x09ad, TryCatch #4 {HttpException -> 0x09ad, blocks: (B:81:0x013c, B:82:0x0142, B:84:0x0146, B:86:0x014e, B:87:0x0163, B:89:0x0167, B:90:0x0171, B:91:0x01a5, B:92:0x01aa, B:97:0x01b5, B:99:0x01b9, B:100:0x01be, B:101:0x01d1, B:103:0x01d5, B:105:0x01dd, B:106:0x01f2, B:108:0x01f6, B:109:0x0200, B:110:0x0234, B:117:0x0246, B:118:0x0250, B:120:0x0254, B:122:0x0258, B:123:0x026c, B:124:0x0272, B:126:0x0276, B:127:0x028a, B:128:0x0290, B:135:0x02a1, B:137:0x02a8, B:138:0x02ad, B:139:0x02c1, B:141:0x02c5, B:143:0x02c9, B:144:0x02dd, B:145:0x02e3, B:147:0x02e7, B:148:0x02fb, B:153:0x0309, B:155:0x030d, B:157:0x0315, B:159:0x031d, B:163:0x0326, B:165:0x032a, B:167:0x032e, B:168:0x0337, B:170:0x033d, B:171:0x0340, B:172:0x0347, B:180:0x035a, B:183:0x0362, B:184:0x0368, B:186:0x0372, B:188:0x0377, B:189:0x0384, B:190:0x0385, B:192:0x0396, B:193:0x039c, B:195:0x03aa, B:196:0x03af, B:199:0x03b8, B:200:0x03c0, B:201:0x03c1, B:207:0x03d1, B:210:0x03d8, B:212:0x03e6, B:217:0x03f8, B:218:0x03fb, B:219:0x03fe, B:221:0x0405, B:222:0x0423, B:227:0x0431, B:229:0x043d, B:231:0x0451, B:232:0x0470, B:234:0x0474, B:236:0x047a, B:238:0x0480, B:240:0x0486, B:241:0x048b, B:243:0x0493, B:245:0x0497, B:247:0x049d, B:249:0x04a3, B:252:0x04aa, B:253:0x04af, B:255:0x04b6, B:257:0x04be, B:259:0x04c6, B:261:0x04d0, B:262:0x04d8, B:265:0x04e5, B:270:0x04ef, B:271:0x04f8, B:273:0x0501, B:275:0x0507, B:280:0x0511, B:282:0x051b, B:283:0x0523, B:285:0x052c, B:290:0x053a, B:292:0x053e, B:293:0x0554, B:294:0x0570, B:298:0x057f, B:304:0x05a6, B:306:0x05aa, B:307:0x05d9, B:309:0x05fc, B:312:0x0609, B:315:0x0625, B:319:0x064f, B:324:0x066f, B:327:0x0680, B:328:0x06ae, B:335:0x06c0, B:336:0x06c7, B:337:0x06c8, B:339:0x06d1, B:340:0x06db, B:343:0x06e4, B:347:0x0703, B:353:0x0715, B:354:0x071c, B:355:0x071d, B:358:0x0729, B:361:0x0735, B:363:0x0739, B:365:0x073d, B:367:0x0741, B:369:0x0747, B:374:0x0751, B:375:0x075a, B:376:0x0762, B:379:0x0768, B:381:0x076c, B:382:0x0770, B:384:0x0774, B:386:0x077e, B:387:0x078d, B:388:0x0792, B:392:0x079e, B:394:0x07a7, B:395:0x07af, B:397:0x07b7, B:401:0x07c6, B:402:0x07d1, B:403:0x07d7, B:405:0x07df, B:408:0x07e6, B:410:0x080a, B:416:0x081c, B:418:0x0822, B:420:0x0826, B:422:0x082e, B:424:0x0838, B:425:0x0840, B:429:0x0847, B:431:0x0851, B:432:0x0855, B:445:0x0872, B:450:0x0885, B:455:0x089a, B:456:0x08a7, B:457:0x08bd, B:458:0x08be, B:459:0x08c5, B:461:0x08cd, B:463:0x08d1, B:465:0x08d9, B:467:0x08e3, B:468:0x08eb, B:472:0x08f2, B:474:0x08fc, B:475:0x0901, B:480:0x0913, B:484:0x0920, B:485:0x0924, B:486:0x092e, B:488:0x0939, B:492:0x0940, B:494:0x094a, B:496:0x094f, B:497:0x0950, B:499:0x0972, B:503:0x0979, B:505:0x0983, B:507:0x09a4), top: B:522:0x013c, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0795  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x079e A[Catch: HttpException -> 0x09ad, TryCatch #4 {HttpException -> 0x09ad, blocks: (B:81:0x013c, B:82:0x0142, B:84:0x0146, B:86:0x014e, B:87:0x0163, B:89:0x0167, B:90:0x0171, B:91:0x01a5, B:92:0x01aa, B:97:0x01b5, B:99:0x01b9, B:100:0x01be, B:101:0x01d1, B:103:0x01d5, B:105:0x01dd, B:106:0x01f2, B:108:0x01f6, B:109:0x0200, B:110:0x0234, B:117:0x0246, B:118:0x0250, B:120:0x0254, B:122:0x0258, B:123:0x026c, B:124:0x0272, B:126:0x0276, B:127:0x028a, B:128:0x0290, B:135:0x02a1, B:137:0x02a8, B:138:0x02ad, B:139:0x02c1, B:141:0x02c5, B:143:0x02c9, B:144:0x02dd, B:145:0x02e3, B:147:0x02e7, B:148:0x02fb, B:153:0x0309, B:155:0x030d, B:157:0x0315, B:159:0x031d, B:163:0x0326, B:165:0x032a, B:167:0x032e, B:168:0x0337, B:170:0x033d, B:171:0x0340, B:172:0x0347, B:180:0x035a, B:183:0x0362, B:184:0x0368, B:186:0x0372, B:188:0x0377, B:189:0x0384, B:190:0x0385, B:192:0x0396, B:193:0x039c, B:195:0x03aa, B:196:0x03af, B:199:0x03b8, B:200:0x03c0, B:201:0x03c1, B:207:0x03d1, B:210:0x03d8, B:212:0x03e6, B:217:0x03f8, B:218:0x03fb, B:219:0x03fe, B:221:0x0405, B:222:0x0423, B:227:0x0431, B:229:0x043d, B:231:0x0451, B:232:0x0470, B:234:0x0474, B:236:0x047a, B:238:0x0480, B:240:0x0486, B:241:0x048b, B:243:0x0493, B:245:0x0497, B:247:0x049d, B:249:0x04a3, B:252:0x04aa, B:253:0x04af, B:255:0x04b6, B:257:0x04be, B:259:0x04c6, B:261:0x04d0, B:262:0x04d8, B:265:0x04e5, B:270:0x04ef, B:271:0x04f8, B:273:0x0501, B:275:0x0507, B:280:0x0511, B:282:0x051b, B:283:0x0523, B:285:0x052c, B:290:0x053a, B:292:0x053e, B:293:0x0554, B:294:0x0570, B:298:0x057f, B:304:0x05a6, B:306:0x05aa, B:307:0x05d9, B:309:0x05fc, B:312:0x0609, B:315:0x0625, B:319:0x064f, B:324:0x066f, B:327:0x0680, B:328:0x06ae, B:335:0x06c0, B:336:0x06c7, B:337:0x06c8, B:339:0x06d1, B:340:0x06db, B:343:0x06e4, B:347:0x0703, B:353:0x0715, B:354:0x071c, B:355:0x071d, B:358:0x0729, B:361:0x0735, B:363:0x0739, B:365:0x073d, B:367:0x0741, B:369:0x0747, B:374:0x0751, B:375:0x075a, B:376:0x0762, B:379:0x0768, B:381:0x076c, B:382:0x0770, B:384:0x0774, B:386:0x077e, B:387:0x078d, B:388:0x0792, B:392:0x079e, B:394:0x07a7, B:395:0x07af, B:397:0x07b7, B:401:0x07c6, B:402:0x07d1, B:403:0x07d7, B:405:0x07df, B:408:0x07e6, B:410:0x080a, B:416:0x081c, B:418:0x0822, B:420:0x0826, B:422:0x082e, B:424:0x0838, B:425:0x0840, B:429:0x0847, B:431:0x0851, B:432:0x0855, B:445:0x0872, B:450:0x0885, B:455:0x089a, B:456:0x08a7, B:457:0x08bd, B:458:0x08be, B:459:0x08c5, B:461:0x08cd, B:463:0x08d1, B:465:0x08d9, B:467:0x08e3, B:468:0x08eb, B:472:0x08f2, B:474:0x08fc, B:475:0x0901, B:480:0x0913, B:484:0x0920, B:485:0x0924, B:486:0x092e, B:488:0x0939, B:492:0x0940, B:494:0x094a, B:496:0x094f, B:497:0x0950, B:499:0x0972, B:503:0x0979, B:505:0x0983, B:507:0x09a4), top: B:522:0x013c, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:403:0x07d7 A[Catch: HttpException -> 0x09ad, TryCatch #4 {HttpException -> 0x09ad, blocks: (B:81:0x013c, B:82:0x0142, B:84:0x0146, B:86:0x014e, B:87:0x0163, B:89:0x0167, B:90:0x0171, B:91:0x01a5, B:92:0x01aa, B:97:0x01b5, B:99:0x01b9, B:100:0x01be, B:101:0x01d1, B:103:0x01d5, B:105:0x01dd, B:106:0x01f2, B:108:0x01f6, B:109:0x0200, B:110:0x0234, B:117:0x0246, B:118:0x0250, B:120:0x0254, B:122:0x0258, B:123:0x026c, B:124:0x0272, B:126:0x0276, B:127:0x028a, B:128:0x0290, B:135:0x02a1, B:137:0x02a8, B:138:0x02ad, B:139:0x02c1, B:141:0x02c5, B:143:0x02c9, B:144:0x02dd, B:145:0x02e3, B:147:0x02e7, B:148:0x02fb, B:153:0x0309, B:155:0x030d, B:157:0x0315, B:159:0x031d, B:163:0x0326, B:165:0x032a, B:167:0x032e, B:168:0x0337, B:170:0x033d, B:171:0x0340, B:172:0x0347, B:180:0x035a, B:183:0x0362, B:184:0x0368, B:186:0x0372, B:188:0x0377, B:189:0x0384, B:190:0x0385, B:192:0x0396, B:193:0x039c, B:195:0x03aa, B:196:0x03af, B:199:0x03b8, B:200:0x03c0, B:201:0x03c1, B:207:0x03d1, B:210:0x03d8, B:212:0x03e6, B:217:0x03f8, B:218:0x03fb, B:219:0x03fe, B:221:0x0405, B:222:0x0423, B:227:0x0431, B:229:0x043d, B:231:0x0451, B:232:0x0470, B:234:0x0474, B:236:0x047a, B:238:0x0480, B:240:0x0486, B:241:0x048b, B:243:0x0493, B:245:0x0497, B:247:0x049d, B:249:0x04a3, B:252:0x04aa, B:253:0x04af, B:255:0x04b6, B:257:0x04be, B:259:0x04c6, B:261:0x04d0, B:262:0x04d8, B:265:0x04e5, B:270:0x04ef, B:271:0x04f8, B:273:0x0501, B:275:0x0507, B:280:0x0511, B:282:0x051b, B:283:0x0523, B:285:0x052c, B:290:0x053a, B:292:0x053e, B:293:0x0554, B:294:0x0570, B:298:0x057f, B:304:0x05a6, B:306:0x05aa, B:307:0x05d9, B:309:0x05fc, B:312:0x0609, B:315:0x0625, B:319:0x064f, B:324:0x066f, B:327:0x0680, B:328:0x06ae, B:335:0x06c0, B:336:0x06c7, B:337:0x06c8, B:339:0x06d1, B:340:0x06db, B:343:0x06e4, B:347:0x0703, B:353:0x0715, B:354:0x071c, B:355:0x071d, B:358:0x0729, B:361:0x0735, B:363:0x0739, B:365:0x073d, B:367:0x0741, B:369:0x0747, B:374:0x0751, B:375:0x075a, B:376:0x0762, B:379:0x0768, B:381:0x076c, B:382:0x0770, B:384:0x0774, B:386:0x077e, B:387:0x078d, B:388:0x0792, B:392:0x079e, B:394:0x07a7, B:395:0x07af, B:397:0x07b7, B:401:0x07c6, B:402:0x07d1, B:403:0x07d7, B:405:0x07df, B:408:0x07e6, B:410:0x080a, B:416:0x081c, B:418:0x0822, B:420:0x0826, B:422:0x082e, B:424:0x0838, B:425:0x0840, B:429:0x0847, B:431:0x0851, B:432:0x0855, B:445:0x0872, B:450:0x0885, B:455:0x089a, B:456:0x08a7, B:457:0x08bd, B:458:0x08be, B:459:0x08c5, B:461:0x08cd, B:463:0x08d1, B:465:0x08d9, B:467:0x08e3, B:468:0x08eb, B:472:0x08f2, B:474:0x08fc, B:475:0x0901, B:480:0x0913, B:484:0x0920, B:485:0x0924, B:486:0x092e, B:488:0x0939, B:492:0x0940, B:494:0x094a, B:496:0x094f, B:497:0x0950, B:499:0x0972, B:503:0x0979, B:505:0x0983, B:507:0x09a4), top: B:522:0x013c, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:410:0x080a A[Catch: HttpException -> 0x09ad, TryCatch #4 {HttpException -> 0x09ad, blocks: (B:81:0x013c, B:82:0x0142, B:84:0x0146, B:86:0x014e, B:87:0x0163, B:89:0x0167, B:90:0x0171, B:91:0x01a5, B:92:0x01aa, B:97:0x01b5, B:99:0x01b9, B:100:0x01be, B:101:0x01d1, B:103:0x01d5, B:105:0x01dd, B:106:0x01f2, B:108:0x01f6, B:109:0x0200, B:110:0x0234, B:117:0x0246, B:118:0x0250, B:120:0x0254, B:122:0x0258, B:123:0x026c, B:124:0x0272, B:126:0x0276, B:127:0x028a, B:128:0x0290, B:135:0x02a1, B:137:0x02a8, B:138:0x02ad, B:139:0x02c1, B:141:0x02c5, B:143:0x02c9, B:144:0x02dd, B:145:0x02e3, B:147:0x02e7, B:148:0x02fb, B:153:0x0309, B:155:0x030d, B:157:0x0315, B:159:0x031d, B:163:0x0326, B:165:0x032a, B:167:0x032e, B:168:0x0337, B:170:0x033d, B:171:0x0340, B:172:0x0347, B:180:0x035a, B:183:0x0362, B:184:0x0368, B:186:0x0372, B:188:0x0377, B:189:0x0384, B:190:0x0385, B:192:0x0396, B:193:0x039c, B:195:0x03aa, B:196:0x03af, B:199:0x03b8, B:200:0x03c0, B:201:0x03c1, B:207:0x03d1, B:210:0x03d8, B:212:0x03e6, B:217:0x03f8, B:218:0x03fb, B:219:0x03fe, B:221:0x0405, B:222:0x0423, B:227:0x0431, B:229:0x043d, B:231:0x0451, B:232:0x0470, B:234:0x0474, B:236:0x047a, B:238:0x0480, B:240:0x0486, B:241:0x048b, B:243:0x0493, B:245:0x0497, B:247:0x049d, B:249:0x04a3, B:252:0x04aa, B:253:0x04af, B:255:0x04b6, B:257:0x04be, B:259:0x04c6, B:261:0x04d0, B:262:0x04d8, B:265:0x04e5, B:270:0x04ef, B:271:0x04f8, B:273:0x0501, B:275:0x0507, B:280:0x0511, B:282:0x051b, B:283:0x0523, B:285:0x052c, B:290:0x053a, B:292:0x053e, B:293:0x0554, B:294:0x0570, B:298:0x057f, B:304:0x05a6, B:306:0x05aa, B:307:0x05d9, B:309:0x05fc, B:312:0x0609, B:315:0x0625, B:319:0x064f, B:324:0x066f, B:327:0x0680, B:328:0x06ae, B:335:0x06c0, B:336:0x06c7, B:337:0x06c8, B:339:0x06d1, B:340:0x06db, B:343:0x06e4, B:347:0x0703, B:353:0x0715, B:354:0x071c, B:355:0x071d, B:358:0x0729, B:361:0x0735, B:363:0x0739, B:365:0x073d, B:367:0x0741, B:369:0x0747, B:374:0x0751, B:375:0x075a, B:376:0x0762, B:379:0x0768, B:381:0x076c, B:382:0x0770, B:384:0x0774, B:386:0x077e, B:387:0x078d, B:388:0x0792, B:392:0x079e, B:394:0x07a7, B:395:0x07af, B:397:0x07b7, B:401:0x07c6, B:402:0x07d1, B:403:0x07d7, B:405:0x07df, B:408:0x07e6, B:410:0x080a, B:416:0x081c, B:418:0x0822, B:420:0x0826, B:422:0x082e, B:424:0x0838, B:425:0x0840, B:429:0x0847, B:431:0x0851, B:432:0x0855, B:445:0x0872, B:450:0x0885, B:455:0x089a, B:456:0x08a7, B:457:0x08bd, B:458:0x08be, B:459:0x08c5, B:461:0x08cd, B:463:0x08d1, B:465:0x08d9, B:467:0x08e3, B:468:0x08eb, B:472:0x08f2, B:474:0x08fc, B:475:0x0901, B:480:0x0913, B:484:0x0920, B:485:0x0924, B:486:0x092e, B:488:0x0939, B:492:0x0940, B:494:0x094a, B:496:0x094f, B:497:0x0950, B:499:0x0972, B:503:0x0979, B:505:0x0983, B:507:0x09a4), top: B:522:0x013c, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:432:0x0855 A[Catch: HttpException -> 0x09ad, TryCatch #4 {HttpException -> 0x09ad, blocks: (B:81:0x013c, B:82:0x0142, B:84:0x0146, B:86:0x014e, B:87:0x0163, B:89:0x0167, B:90:0x0171, B:91:0x01a5, B:92:0x01aa, B:97:0x01b5, B:99:0x01b9, B:100:0x01be, B:101:0x01d1, B:103:0x01d5, B:105:0x01dd, B:106:0x01f2, B:108:0x01f6, B:109:0x0200, B:110:0x0234, B:117:0x0246, B:118:0x0250, B:120:0x0254, B:122:0x0258, B:123:0x026c, B:124:0x0272, B:126:0x0276, B:127:0x028a, B:128:0x0290, B:135:0x02a1, B:137:0x02a8, B:138:0x02ad, B:139:0x02c1, B:141:0x02c5, B:143:0x02c9, B:144:0x02dd, B:145:0x02e3, B:147:0x02e7, B:148:0x02fb, B:153:0x0309, B:155:0x030d, B:157:0x0315, B:159:0x031d, B:163:0x0326, B:165:0x032a, B:167:0x032e, B:168:0x0337, B:170:0x033d, B:171:0x0340, B:172:0x0347, B:180:0x035a, B:183:0x0362, B:184:0x0368, B:186:0x0372, B:188:0x0377, B:189:0x0384, B:190:0x0385, B:192:0x0396, B:193:0x039c, B:195:0x03aa, B:196:0x03af, B:199:0x03b8, B:200:0x03c0, B:201:0x03c1, B:207:0x03d1, B:210:0x03d8, B:212:0x03e6, B:217:0x03f8, B:218:0x03fb, B:219:0x03fe, B:221:0x0405, B:222:0x0423, B:227:0x0431, B:229:0x043d, B:231:0x0451, B:232:0x0470, B:234:0x0474, B:236:0x047a, B:238:0x0480, B:240:0x0486, B:241:0x048b, B:243:0x0493, B:245:0x0497, B:247:0x049d, B:249:0x04a3, B:252:0x04aa, B:253:0x04af, B:255:0x04b6, B:257:0x04be, B:259:0x04c6, B:261:0x04d0, B:262:0x04d8, B:265:0x04e5, B:270:0x04ef, B:271:0x04f8, B:273:0x0501, B:275:0x0507, B:280:0x0511, B:282:0x051b, B:283:0x0523, B:285:0x052c, B:290:0x053a, B:292:0x053e, B:293:0x0554, B:294:0x0570, B:298:0x057f, B:304:0x05a6, B:306:0x05aa, B:307:0x05d9, B:309:0x05fc, B:312:0x0609, B:315:0x0625, B:319:0x064f, B:324:0x066f, B:327:0x0680, B:328:0x06ae, B:335:0x06c0, B:336:0x06c7, B:337:0x06c8, B:339:0x06d1, B:340:0x06db, B:343:0x06e4, B:347:0x0703, B:353:0x0715, B:354:0x071c, B:355:0x071d, B:358:0x0729, B:361:0x0735, B:363:0x0739, B:365:0x073d, B:367:0x0741, B:369:0x0747, B:374:0x0751, B:375:0x075a, B:376:0x0762, B:379:0x0768, B:381:0x076c, B:382:0x0770, B:384:0x0774, B:386:0x077e, B:387:0x078d, B:388:0x0792, B:392:0x079e, B:394:0x07a7, B:395:0x07af, B:397:0x07b7, B:401:0x07c6, B:402:0x07d1, B:403:0x07d7, B:405:0x07df, B:408:0x07e6, B:410:0x080a, B:416:0x081c, B:418:0x0822, B:420:0x0826, B:422:0x082e, B:424:0x0838, B:425:0x0840, B:429:0x0847, B:431:0x0851, B:432:0x0855, B:445:0x0872, B:450:0x0885, B:455:0x089a, B:456:0x08a7, B:457:0x08bd, B:458:0x08be, B:459:0x08c5, B:461:0x08cd, B:463:0x08d1, B:465:0x08d9, B:467:0x08e3, B:468:0x08eb, B:472:0x08f2, B:474:0x08fc, B:475:0x0901, B:480:0x0913, B:484:0x0920, B:485:0x0924, B:486:0x092e, B:488:0x0939, B:492:0x0940, B:494:0x094a, B:496:0x094f, B:497:0x0950, B:499:0x0972, B:503:0x0979, B:505:0x0983, B:507:0x09a4), top: B:522:0x013c, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:475:0x0901 A[Catch: HttpException -> 0x09ad, TryCatch #4 {HttpException -> 0x09ad, blocks: (B:81:0x013c, B:82:0x0142, B:84:0x0146, B:86:0x014e, B:87:0x0163, B:89:0x0167, B:90:0x0171, B:91:0x01a5, B:92:0x01aa, B:97:0x01b5, B:99:0x01b9, B:100:0x01be, B:101:0x01d1, B:103:0x01d5, B:105:0x01dd, B:106:0x01f2, B:108:0x01f6, B:109:0x0200, B:110:0x0234, B:117:0x0246, B:118:0x0250, B:120:0x0254, B:122:0x0258, B:123:0x026c, B:124:0x0272, B:126:0x0276, B:127:0x028a, B:128:0x0290, B:135:0x02a1, B:137:0x02a8, B:138:0x02ad, B:139:0x02c1, B:141:0x02c5, B:143:0x02c9, B:144:0x02dd, B:145:0x02e3, B:147:0x02e7, B:148:0x02fb, B:153:0x0309, B:155:0x030d, B:157:0x0315, B:159:0x031d, B:163:0x0326, B:165:0x032a, B:167:0x032e, B:168:0x0337, B:170:0x033d, B:171:0x0340, B:172:0x0347, B:180:0x035a, B:183:0x0362, B:184:0x0368, B:186:0x0372, B:188:0x0377, B:189:0x0384, B:190:0x0385, B:192:0x0396, B:193:0x039c, B:195:0x03aa, B:196:0x03af, B:199:0x03b8, B:200:0x03c0, B:201:0x03c1, B:207:0x03d1, B:210:0x03d8, B:212:0x03e6, B:217:0x03f8, B:218:0x03fb, B:219:0x03fe, B:221:0x0405, B:222:0x0423, B:227:0x0431, B:229:0x043d, B:231:0x0451, B:232:0x0470, B:234:0x0474, B:236:0x047a, B:238:0x0480, B:240:0x0486, B:241:0x048b, B:243:0x0493, B:245:0x0497, B:247:0x049d, B:249:0x04a3, B:252:0x04aa, B:253:0x04af, B:255:0x04b6, B:257:0x04be, B:259:0x04c6, B:261:0x04d0, B:262:0x04d8, B:265:0x04e5, B:270:0x04ef, B:271:0x04f8, B:273:0x0501, B:275:0x0507, B:280:0x0511, B:282:0x051b, B:283:0x0523, B:285:0x052c, B:290:0x053a, B:292:0x053e, B:293:0x0554, B:294:0x0570, B:298:0x057f, B:304:0x05a6, B:306:0x05aa, B:307:0x05d9, B:309:0x05fc, B:312:0x0609, B:315:0x0625, B:319:0x064f, B:324:0x066f, B:327:0x0680, B:328:0x06ae, B:335:0x06c0, B:336:0x06c7, B:337:0x06c8, B:339:0x06d1, B:340:0x06db, B:343:0x06e4, B:347:0x0703, B:353:0x0715, B:354:0x071c, B:355:0x071d, B:358:0x0729, B:361:0x0735, B:363:0x0739, B:365:0x073d, B:367:0x0741, B:369:0x0747, B:374:0x0751, B:375:0x075a, B:376:0x0762, B:379:0x0768, B:381:0x076c, B:382:0x0770, B:384:0x0774, B:386:0x077e, B:387:0x078d, B:388:0x0792, B:392:0x079e, B:394:0x07a7, B:395:0x07af, B:397:0x07b7, B:401:0x07c6, B:402:0x07d1, B:403:0x07d7, B:405:0x07df, B:408:0x07e6, B:410:0x080a, B:416:0x081c, B:418:0x0822, B:420:0x0826, B:422:0x082e, B:424:0x0838, B:425:0x0840, B:429:0x0847, B:431:0x0851, B:432:0x0855, B:445:0x0872, B:450:0x0885, B:455:0x089a, B:456:0x08a7, B:457:0x08bd, B:458:0x08be, B:459:0x08c5, B:461:0x08cd, B:463:0x08d1, B:465:0x08d9, B:467:0x08e3, B:468:0x08eb, B:472:0x08f2, B:474:0x08fc, B:475:0x0901, B:480:0x0913, B:484:0x0920, B:485:0x0924, B:486:0x092e, B:488:0x0939, B:492:0x0940, B:494:0x094a, B:496:0x094f, B:497:0x0950, B:499:0x0972, B:503:0x0979, B:505:0x0983, B:507:0x09a4), top: B:522:0x013c, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cc A[Catch: HttpException -> 0x09b1, TryCatch #3 {HttpException -> 0x09b1, blocks: (B:3:0x0004, B:6:0x0009, B:8:0x000d, B:9:0x0013, B:11:0x0019, B:13:0x0021, B:15:0x002b, B:25:0x005c, B:29:0x0071, B:31:0x0077, B:33:0x007f, B:35:0x0083, B:36:0x00a3, B:40:0x00ab, B:42:0x00b1, B:43:0x00b6, B:44:0x00be, B:45:0x00c8, B:47:0x00cc, B:49:0x00d2, B:52:0x00d9, B:53:0x00de, B:55:0x00e0, B:57:0x00e2, B:59:0x00ef, B:60:0x00f7, B:62:0x0101, B:64:0x0105, B:66:0x0109, B:67:0x010e, B:70:0x011c, B:71:0x0120, B:72:0x0125, B:73:0x0126, B:209:0x03d5, B:400:0x07c4, B:482:0x091b), top: B:521:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:524:0x0470 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:543:0x092e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:544:0x0983 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e0 A[Catch: HttpException -> 0x09b1, TryCatch #3 {HttpException -> 0x09b1, blocks: (B:3:0x0004, B:6:0x0009, B:8:0x000d, B:9:0x0013, B:11:0x0019, B:13:0x0021, B:15:0x002b, B:25:0x005c, B:29:0x0071, B:31:0x0077, B:33:0x007f, B:35:0x0083, B:36:0x00a3, B:40:0x00ab, B:42:0x00b1, B:43:0x00b6, B:44:0x00be, B:45:0x00c8, B:47:0x00cc, B:49:0x00d2, B:52:0x00d9, B:53:0x00de, B:55:0x00e0, B:57:0x00e2, B:59:0x00ef, B:60:0x00f7, B:62:0x0101, B:64:0x0105, B:66:0x0109, B:67:0x010e, B:70:0x011c, B:71:0x0120, B:72:0x0125, B:73:0x0126, B:209:0x03d5, B:400:0x07c4, B:482:0x091b), top: B:521:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0101 A[Catch: HttpException -> 0x09b1, TryCatch #3 {HttpException -> 0x09b1, blocks: (B:3:0x0004, B:6:0x0009, B:8:0x000d, B:9:0x0013, B:11:0x0019, B:13:0x0021, B:15:0x002b, B:25:0x005c, B:29:0x0071, B:31:0x0077, B:33:0x007f, B:35:0x0083, B:36:0x00a3, B:40:0x00ab, B:42:0x00b1, B:43:0x00b6, B:44:0x00be, B:45:0x00c8, B:47:0x00cc, B:49:0x00d2, B:52:0x00d9, B:53:0x00de, B:55:0x00e0, B:57:0x00e2, B:59:0x00ef, B:60:0x00f7, B:62:0x0101, B:64:0x0105, B:66:0x0109, B:67:0x010e, B:70:0x011c, B:71:0x0120, B:72:0x0125, B:73:0x0126, B:209:0x03d5, B:400:0x07c4, B:482:0x091b), top: B:521:0x0004 }] */
    /* JADX WARN: Type inference failed for: r3v133, types: [org.eclipse.jetty.http.HttpParser$EventHandler] */
    /* JADX WARN: Type inference failed for: r3v138, types: [org.eclipse.jetty.io.BufferCache, org.eclipse.jetty.http.HttpHeaderValues] */
    /* JADX WARN: Type inference failed for: r3v143, types: [org.eclipse.jetty.io.BufferCache, org.eclipse.jetty.http.HttpHeaderValues] */
    /* JADX WARN: Type inference failed for: r3v144, types: [org.eclipse.jetty.io.BufferCache, org.eclipse.jetty.http.HttpHeaderValues] */
    /* JADX WARN: Type inference failed for: r7v19, types: [org.eclipse.jetty.io.AbstractBuffer, org.eclipse.jetty.io.Buffer] */
    /* JADX WARN: Type inference failed for: r7v20, types: [org.eclipse.jetty.io.Buffer] */
    /* JADX WARN: Type inference failed for: r7v21, types: [org.eclipse.jetty.io.Buffer] */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int parseNext() throws IOException {
        HttpException e;
        IOException iOException;
        int i;
        int i2;
        IOException e2;
        int length;
        int i3;
        int i4;
        Buffer buffer;
        byte b;
        long j;
        int i5;
        int i6;
        boolean z = false;
        byte b2 = 0;
        try {
            if (this._state == 0) {
                return 0;
            }
            if (this._buffer == null) {
                this._buffer = getHeaderBuffer();
            }
            if (this._state == 2 && this._contentPosition == this._contentLength) {
                this._state = 0;
                this._handler.messageComplete(this._contentPosition);
                return 1;
            }
            int length2 = this._buffer.length();
            if (length2 == 0) {
                try {
                    i = fill();
                } catch (IOException e3) {
                    e2 = e3;
                    i = -1;
                }
                try {
                    LOG.debug("filled {}/{}", Integer.valueOf(i), Integer.valueOf(this._buffer.length()));
                    iOException = null;
                } catch (IOException e4) {
                    e2 = e4;
                    i = i;
                    LOG.debug(toString(), e2);
                    iOException = e2;
                    if (i <= 0) {
                    }
                    length2 = this._buffer.length();
                    byte[] array = this._buffer.array();
                    int i7 = this._state;
                    while (this._state < 0) {
                    }
                    if (this._responseStatus > 0) {
                    }
                    length = this._buffer.length();
                    i3 = this._state;
                    while (this._state > 0) {
                    }
                    return i2;
                }
                if (i <= 0) {
                    i2 = 1;
                } else if (i < 0) {
                    this._persistent = false;
                    if (this._state > 0 && this._buffer.length() > 0 && !this._headResponse) {
                        Buffer buffer2 = this._buffer.get(this._buffer.length());
                        this._contentPosition += buffer2.length();
                        this._contentView.update(buffer2);
                        this._handler.content(buffer2);
                    }
                    int i8 = this._state;
                    if (i8 != 0) {
                        if (i8 == 1) {
                            this._state = 0;
                            this._handler.messageComplete(this._contentPosition);
                        } else if (i8 != 7) {
                            this._state = 0;
                            if (!this._headResponse) {
                                this._handler.earlyEOF();
                            }
                            this._handler.messageComplete(this._contentPosition);
                        }
                        if (iOException != null) {
                            if (!isComplete() && !isIdle()) {
                                throw new EofException();
                            }
                            return -1;
                        }
                        throw iOException;
                    }
                    this._state = 0;
                    if (iOException != null) {
                    }
                } else {
                    i2 = 0;
                }
                length2 = this._buffer.length();
            } else {
                i2 = 0;
            }
            byte[] array2 = this._buffer.array();
            int i72 = this._state;
            while (this._state < 0) {
                int i9 = length2 - 1;
                if (length2 > 0) {
                    if (i72 != this._state) {
                        i2++;
                        i72 = this._state;
                    }
                    byte b3 = this._buffer.get();
                    if (this._eol != 13) {
                        this._eol = b2;
                        switch (this._state) {
                            case -14:
                                this._contentLength = -3L;
                                this._cached = null;
                                if (b3 > 32 || b3 < 0) {
                                    this._buffer.mark();
                                    this._state = -13;
                                }
                                length2 = i9;
                                break;
                            case -13:
                                if (b3 == 32) {
                                    this._tok0.update(this._buffer.markIndex(), this._buffer.getIndex() - 1);
                                    this._responseStatus = HttpVersions.CACHE.get(this._tok0) == null ? -1 : 0;
                                    this._state = -12;
                                    break;
                                } else {
                                    if (b3 < 32 && b3 >= 0) {
                                        throw new HttpException(400);
                                    }
                                    length2 = i9;
                                    break;
                                }
                            case -12:
                                if (b3 <= 32 && b3 >= 0) {
                                    if (b3 >= 32) {
                                        length2 = i9;
                                        break;
                                    } else {
                                        throw new HttpException(400);
                                    }
                                }
                                this._buffer.mark();
                                if (this._responseStatus >= 0) {
                                    this._state = -11;
                                    this._responseStatus = b3 - 48;
                                } else {
                                    this._state = -10;
                                }
                                length2 = i9;
                            case -11:
                                if (b3 != 32) {
                                    if (b3 < 48 || b3 > 57) {
                                        if (b3 >= 32 || b3 < 0) {
                                            this._state = -10;
                                            this._responseStatus = -1;
                                            length2 = i9;
                                            break;
                                        } else {
                                            this._handler.startResponse(HttpMethods.CACHE.lookup(this._tok0), this._responseStatus, null);
                                            this._eol = b3;
                                            this._state = -5;
                                            this._tok0.setPutIndex(this._tok0.getIndex());
                                            this._tok1.setPutIndex(this._tok1.getIndex());
                                            this._multiLineValue = null;
                                            break;
                                        }
                                    } else {
                                        this._responseStatus = (this._responseStatus * 10) + (b3 - 48);
                                        break;
                                    }
                                } else {
                                    this._tok1.update(this._buffer.markIndex(), this._buffer.getIndex() - 1);
                                    this._state = -9;
                                    break;
                                }
                                break;
                            case -10:
                                if (b3 == 32) {
                                    this._tok1.update(this._buffer.markIndex(), this._buffer.getIndex() - 1);
                                    this._state = -9;
                                    break;
                                } else {
                                    if (b3 < 32 && b3 >= 0) {
                                        this._handler.startRequest(HttpMethods.CACHE.lookup(this._tok0), this._buffer.sliceFromMark(), null);
                                        this._persistent = false;
                                        this._state = 7;
                                        this._handler.headerComplete();
                                        this._handler.messageComplete(this._contentPosition);
                                        return 1;
                                    }
                                    length2 = i9;
                                    break;
                                }
                            case -9:
                                if (b3 <= 32 && b3 >= 0) {
                                    if (b3 < 32) {
                                        if (this._responseStatus > 0) {
                                            this._handler.startResponse(HttpMethods.CACHE.lookup(this._tok0), this._responseStatus, null);
                                            this._eol = b3;
                                            this._state = -5;
                                            this._tok0.setPutIndex(this._tok0.getIndex());
                                            this._tok1.setPutIndex(this._tok1.getIndex());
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
                                    length2 = i9;
                                    break;
                                }
                                this._buffer.mark();
                                this._state = -6;
                                length2 = i9;
                            case -8:
                            case -7:
                            default:
                                length2 = i9;
                                break;
                            case -6:
                                if (b3 == 13 || b3 == 10) {
                                    if (this._responseStatus > 0) {
                                        EventHandler eventHandler = this._handler;
                                        buffer = HttpVersions.CACHE.lookup(this._tok0);
                                        eventHandler.startResponse(buffer, this._responseStatus, this._buffer.sliceFromMark());
                                    } else {
                                        EventHandler eventHandler2 = this._handler;
                                        Buffer lookup = HttpMethods.CACHE.lookup(this._tok0);
                                        View.CaseInsensitive caseInsensitive = this._tok1;
                                        Buffer lookup2 = HttpVersions.CACHE.lookup(this._buffer.sliceFromMark());
                                        eventHandler2.startRequest(lookup, caseInsensitive, lookup2);
                                        buffer = lookup2;
                                    }
                                    this._eol = b3;
                                    this._persistent = HttpVersions.CACHE.getOrdinal(buffer) >= 11;
                                    this._state = -5;
                                    this._tok0.setPutIndex(this._tok0.getIndex());
                                    this._tok1.setPutIndex(this._tok1.getIndex());
                                    this._multiLineValue = null;
                                    break;
                                }
                                length2 = i9;
                                break;
                            case -5:
                                if (b3 == 9 || b3 == 32 || b3 == 58) {
                                    this._length = -1;
                                    this._state = -2;
                                } else {
                                    if (this._cached == null && this._tok0.length() <= 0 && this._tok1.length() <= 0 && this._multiLineValue == null) {
                                        b = b3;
                                        this._buffer.setMarkIndex(-1);
                                        if (!(b != 13 || b == 10)) {
                                            this._length = 1;
                                            this._buffer.mark();
                                            this._state = -4;
                                            if (array2 != null) {
                                                this._cached = HttpHeaders.CACHE.getBest(array2, this._buffer.markIndex(), i9 + 1);
                                                if (this._cached != null) {
                                                    this._length = this._cached.length();
                                                    this._buffer.setGetIndex(this._buffer.markIndex() + this._length);
                                                    length2 = this._buffer.length();
                                                    break;
                                                }
                                            }
                                        }
                                        if (this._responseStatus <= 0 && (this._responseStatus == 304 || this._responseStatus == 204 || this._responseStatus < 200)) {
                                            this._contentLength = 0L;
                                        } else if (this._contentLength == -3) {
                                            if (!(this._responseStatus == 0 || this._responseStatus == 304 || this._responseStatus == 204 || this._responseStatus < 200)) {
                                                this._contentLength = -1L;
                                            }
                                            j = 0;
                                            this._contentLength = 0L;
                                            this._contentPosition = j;
                                            this._eol = b;
                                            if (this._eol == 13 && this._buffer.hasContent() && this._buffer.peek() == 10) {
                                                this._eol = this._buffer.get();
                                            }
                                            i5 = this._contentLength <= 2147483647L ? Integer.MAX_VALUE : (int) this._contentLength;
                                            if (i5 != -2) {
                                                this._state = 3;
                                                this._handler.headerComplete();
                                            } else if (i5 == -1) {
                                                this._state = 1;
                                                this._handler.headerComplete();
                                            } else if (i5 != 0) {
                                                this._state = 2;
                                                this._handler.headerComplete();
                                            } else {
                                                this._handler.headerComplete();
                                                if (!this._persistent && (this._responseStatus < 100 || this._responseStatus >= 200)) {
                                                    i6 = 7;
                                                    this._state = i6;
                                                    this._handler.messageComplete(this._contentPosition);
                                                    return 1;
                                                }
                                                i6 = 0;
                                                this._state = i6;
                                                this._handler.messageComplete(this._contentPosition);
                                                return 1;
                                            }
                                            return 1;
                                        }
                                        j = 0;
                                        this._contentPosition = j;
                                        this._eol = b;
                                        if (this._eol == 13) {
                                            this._eol = this._buffer.get();
                                        }
                                        if (this._contentLength <= 2147483647L) {
                                        }
                                        if (i5 != -2) {
                                        }
                                        return 1;
                                    }
                                    Buffer lookup3 = this._cached != null ? this._cached : HttpHeaders.CACHE.lookup(this._tok0);
                                    this._cached = null;
                                    ?? byteArrayBuffer = this._multiLineValue == null ? this._tok1 : new ByteArrayBuffer(this._multiLineValue);
                                    int ordinal = HttpHeaders.CACHE.getOrdinal(lookup3);
                                    if (ordinal >= 0) {
                                        if (ordinal == 1) {
                                            b = b3;
                                            int ordinal2 = HttpHeaderValues.CACHE.getOrdinal(byteArrayBuffer);
                                            if (ordinal2 == -1) {
                                                for (String str : byteArrayBuffer.toString().split(CommonUtils.COMMA_STR)) {
                                                    int ordinal3 = HttpHeaderValues.CACHE.getOrdinal(str.trim());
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
                                        } else if (ordinal == 5) {
                                            b = b3;
                                            byteArrayBuffer = HttpHeaderValues.CACHE.lookup(byteArrayBuffer);
                                            if (2 == HttpHeaderValues.CACHE.getOrdinal(byteArrayBuffer)) {
                                                this._contentLength = -2L;
                                            } else {
                                                String buffer3 = byteArrayBuffer.toString("ISO-8859-1");
                                                if (buffer3.endsWith("chunked")) {
                                                    this._contentLength = -2L;
                                                } else if (buffer3.indexOf("chunked") >= 0) {
                                                    throw new HttpException(400, null);
                                                }
                                            }
                                        } else if (ordinal == 12 && this._contentLength != -2) {
                                            try {
                                                this._contentLength = BufferUtil.toLong(byteArrayBuffer);
                                                b = b3;
                                                if (this._contentLength <= 0) {
                                                    this._contentLength = 0L;
                                                }
                                            } catch (NumberFormatException e5) {
                                                LOG.ignore(e5);
                                                throw new HttpException(400);
                                            }
                                        }
                                        this._handler.parsedHeader(lookup3, byteArrayBuffer);
                                        this._tok0.setPutIndex(this._tok0.getIndex());
                                        this._tok1.setPutIndex(this._tok1.getIndex());
                                        this._multiLineValue = null;
                                        this._buffer.setMarkIndex(-1);
                                        if (b != 13) {
                                            this._length = 1;
                                            this._buffer.mark();
                                            this._state = -4;
                                            if (array2 != null) {
                                            }
                                        }
                                        if (this._responseStatus <= 0) {
                                        }
                                        if (this._contentLength == -3) {
                                        }
                                        j = 0;
                                        this._contentPosition = j;
                                        this._eol = b;
                                        if (this._eol == 13) {
                                        }
                                        if (this._contentLength <= 2147483647L) {
                                        }
                                        if (i5 != -2) {
                                        }
                                        return 1;
                                    }
                                    b = b3;
                                    this._handler.parsedHeader(lookup3, byteArrayBuffer);
                                    this._tok0.setPutIndex(this._tok0.getIndex());
                                    this._tok1.setPutIndex(this._tok1.getIndex());
                                    this._multiLineValue = null;
                                    this._buffer.setMarkIndex(-1);
                                    if (b != 13) {
                                    }
                                    if (this._responseStatus <= 0) {
                                    }
                                    if (this._contentLength == -3) {
                                    }
                                    j = 0;
                                    this._contentPosition = j;
                                    this._eol = b;
                                    if (this._eol == 13) {
                                    }
                                    if (this._contentLength <= 2147483647L) {
                                    }
                                    if (i5 != -2) {
                                    }
                                    return 1;
                                }
                                length2 = i9;
                                break;
                            case -4:
                                if (b3 != 9) {
                                    if (b3 == 10 || b3 == 13) {
                                        if (this._length > 0) {
                                            this._tok0.update(this._buffer.markIndex(), this._buffer.markIndex() + this._length);
                                        }
                                        this._eol = b3;
                                        this._state = -5;
                                    } else if (b3 != 32) {
                                        if (b3 != 58) {
                                            this._cached = null;
                                            if (this._length == -1) {
                                                this._buffer.mark();
                                            }
                                            this._length = this._buffer.getIndex() - this._buffer.markIndex();
                                            this._state = -3;
                                        } else {
                                            if (this._length > 0 && this._cached == null) {
                                                this._tok0.update(this._buffer.markIndex(), this._buffer.markIndex() + this._length);
                                            }
                                            this._length = -1;
                                            this._state = -2;
                                        }
                                    }
                                }
                                length2 = i9;
                                break;
                            case -3:
                                if (b3 != 9) {
                                    if (b3 == 10 || b3 == 13) {
                                        if (this._length > 0) {
                                            this._tok0.update(this._buffer.markIndex(), this._buffer.markIndex() + this._length);
                                        }
                                        this._eol = b3;
                                        this._state = -5;
                                    } else if (b3 != 32) {
                                        if (b3 != 58) {
                                            this._cached = null;
                                            this._length++;
                                        } else {
                                            if (this._length > 0 && this._cached == null) {
                                                this._tok0.update(this._buffer.markIndex(), this._buffer.markIndex() + this._length);
                                            }
                                            this._length = -1;
                                            this._state = -2;
                                        }
                                    }
                                    length2 = i9;
                                    break;
                                }
                                this._state = -4;
                                length2 = i9;
                                break;
                            case -2:
                                if (b3 != 9) {
                                    if (b3 == 10 || b3 == 13) {
                                        if (this._length > 0) {
                                            if (this._tok1.length() == 0) {
                                                this._tok1.update(this._buffer.markIndex(), this._buffer.markIndex() + this._length);
                                            } else {
                                                if (this._multiLineValue == null) {
                                                    this._multiLineValue = this._tok1.toString("ISO-8859-1");
                                                }
                                                this._tok1.update(this._buffer.markIndex(), this._buffer.markIndex() + this._length);
                                                this._multiLineValue += ConstantUtils.PLACEHOLDER_STR_ONE + this._tok1.toString("ISO-8859-1");
                                            }
                                        }
                                        this._eol = b3;
                                        this._state = -5;
                                    } else if (b3 != 32) {
                                        if (this._length == -1) {
                                            this._buffer.mark();
                                        }
                                        this._length = this._buffer.getIndex() - this._buffer.markIndex();
                                        this._state = -1;
                                    }
                                }
                                length2 = i9;
                                break;
                            case -1:
                                if (b3 != 9) {
                                    if (b3 == 10 || b3 == 13) {
                                        if (this._length > 0) {
                                            if (this._tok1.length() == 0) {
                                                this._tok1.update(this._buffer.markIndex(), this._buffer.markIndex() + this._length);
                                            } else {
                                                if (this._multiLineValue == null) {
                                                    this._multiLineValue = this._tok1.toString("ISO-8859-1");
                                                }
                                                this._tok1.update(this._buffer.markIndex(), this._buffer.markIndex() + this._length);
                                                this._multiLineValue += ConstantUtils.PLACEHOLDER_STR_ONE + this._tok1.toString("ISO-8859-1");
                                            }
                                        }
                                        this._eol = b3;
                                        this._state = -5;
                                    } else if (b3 != 32) {
                                        try {
                                            this._length++;
                                        } catch (HttpException e6) {
                                            e = e6;
                                            z = false;
                                            this._persistent = z;
                                            this._state = 7;
                                            throw e;
                                        }
                                    }
                                    length2 = i9;
                                    break;
                                }
                                this._state = -2;
                                length2 = i9;
                        }
                        b2 = 0;
                    } else if (b3 == 10) {
                        this._eol = (byte) 10;
                    } else {
                        throw new HttpException(400);
                    }
                    length2 = i9;
                    b2 = 0;
                } else {
                    if (this._responseStatus > 0 && this._headResponse) {
                        if (!this._persistent && (this._responseStatus < 100 || this._responseStatus >= 200)) {
                            i4 = 7;
                            this._state = i4;
                            this._handler.messageComplete(this._contentLength);
                        }
                        i4 = 0;
                        this._state = i4;
                        this._handler.messageComplete(this._contentLength);
                    }
                    length = this._buffer.length();
                    i3 = this._state;
                    while (this._state > 0 && length > 0) {
                        if (i3 != this._state) {
                            i2++;
                            i3 = this._state;
                        }
                        if (this._eol == 13 || this._buffer.peek() != 10) {
                            this._eol = (byte) 0;
                            switch (this._state) {
                                case 1:
                                    Buffer buffer4 = this._buffer.get(this._buffer.length());
                                    this._contentPosition += buffer4.length();
                                    this._contentView.update(buffer4);
                                    this._handler.content(buffer4);
                                    return 1;
                                case 2:
                                    long j2 = this._contentLength - this._contentPosition;
                                    if (j2 == 0) {
                                        this._state = this._persistent ? 0 : 7;
                                        this._handler.messageComplete(this._contentPosition);
                                        return 1;
                                    }
                                    if (length > j2) {
                                        length = (int) j2;
                                    }
                                    Buffer buffer5 = this._buffer.get(length);
                                    this._contentPosition += buffer5.length();
                                    this._contentView.update(buffer5);
                                    this._handler.content(buffer5);
                                    if (this._contentPosition == this._contentLength) {
                                        this._state = this._persistent ? 0 : 7;
                                        this._handler.messageComplete(this._contentPosition);
                                    }
                                    return 1;
                                case 3:
                                    byte peek = this._buffer.peek();
                                    if (!(peek == 13 || peek == 10)) {
                                        if (peek <= 32) {
                                            this._buffer.get();
                                            break;
                                        } else {
                                            this._chunkLength = 0;
                                            this._chunkPosition = 0;
                                            this._state = 4;
                                            break;
                                        }
                                    }
                                    this._eol = this._buffer.get();
                                case 4:
                                    byte b4 = this._buffer.get();
                                    if (!(b4 == 13 || b4 == 10)) {
                                        if (b4 > 32 && b4 != 59) {
                                            if (b4 >= 48 && b4 <= 57) {
                                                this._chunkLength = (this._chunkLength * 16) + (b4 - 48);
                                            } else if (b4 >= 97 && b4 <= 102) {
                                                this._chunkLength = (this._chunkLength * 16) + ((b4 + 10) - 97);
                                            } else if (b4 < 65 || b4 > 70) {
                                                throw new IOException("bad chunk char: " + ((int) b4));
                                            } else {
                                                this._chunkLength = (this._chunkLength * 16) + ((b4 + 10) - 65);
                                            }
                                            break;
                                        }
                                        this._state = 5;
                                    }
                                    this._eol = b4;
                                    if (this._chunkLength == 0) {
                                        if (this._eol == 13 && this._buffer.hasContent() && this._buffer.peek() == 10) {
                                            this._eol = this._buffer.get();
                                        }
                                        this._state = this._persistent ? 0 : 7;
                                        this._handler.messageComplete(this._contentPosition);
                                        return 1;
                                    }
                                    this._state = 6;
                                    break;
                                case 5:
                                    byte b5 = this._buffer.get();
                                    if (b5 != 13) {
                                        if (b5 == 10) {
                                        }
                                        break;
                                    }
                                    this._eol = b5;
                                    if (this._chunkLength == 0) {
                                        if (this._eol == 13 && this._buffer.hasContent() && this._buffer.peek() == 10) {
                                            this._eol = this._buffer.get();
                                        }
                                        this._state = this._persistent ? 0 : 7;
                                        this._handler.messageComplete(this._contentPosition);
                                        return 1;
                                    }
                                    this._state = 6;
                                    break;
                                case 6:
                                    int i10 = this._chunkLength - this._chunkPosition;
                                    if (i10 == 0) {
                                        this._state = 3;
                                        break;
                                    } else {
                                        if (length > i10) {
                                            length = i10;
                                        }
                                        Buffer buffer6 = this._buffer.get(length);
                                        this._contentPosition += buffer6.length();
                                        this._chunkPosition += buffer6.length();
                                        this._contentView.update(buffer6);
                                        this._handler.content(buffer6);
                                        return 1;
                                    }
                                case 7:
                                    if (this._buffer.length() > 2) {
                                        this._state = 0;
                                        this._endp.close();
                                    } else {
                                        while (this._buffer.length() > 0) {
                                            if (!Character.isWhitespace(this._buffer.get())) {
                                                this._state = 0;
                                                this._endp.close();
                                                this._buffer.clear();
                                            }
                                        }
                                    }
                                    this._buffer.clear();
                                    break;
                            }
                            length = this._buffer.length();
                        } else {
                            this._eol = this._buffer.get();
                            length = this._buffer.length();
                        }
                    }
                    return i2;
                }
            }
            if (this._responseStatus > 0) {
                if (!this._persistent) {
                    i4 = 7;
                    this._state = i4;
                    this._handler.messageComplete(this._contentLength);
                }
                i4 = 0;
                this._state = i4;
                this._handler.messageComplete(this._contentLength);
            }
            length = this._buffer.length();
            i3 = this._state;
            while (this._state > 0) {
                if (i3 != this._state) {
                }
                if (this._eol == 13) {
                }
                this._eol = (byte) 0;
                switch (this._state) {
                }
                length = this._buffer.length();
            }
            return i2;
        } catch (HttpException e7) {
            e = e7;
        }
    }

    protected int fill() throws IOException {
        Buffer buffer;
        if (this._buffer == null) {
            this._buffer = getHeaderBuffer();
        }
        if (this._state > 0) {
            Buffer buffer2 = this._buffer;
            Buffer buffer3 = this._header;
            if (buffer2 == buffer3 && buffer3 != null && !buffer3.hasContent() && (buffer = this._body) != null && buffer.hasContent()) {
                this._buffer = this._body;
                return this._buffer.length();
            }
        }
        Buffer buffer4 = this._buffer;
        Buffer buffer5 = this._header;
        if (buffer4 == buffer5 && this._state > 0 && buffer5.length() == 0 && ((this._forceContentBuffer || this._contentLength - this._contentPosition > this._header.capacity()) && !(this._body == null && this._buffers == null))) {
            if (this._body == null) {
                this._body = this._buffers.getBuffer();
            }
            this._buffer = this._body;
        }
        if (this._endp == null) {
            return -1;
        }
        if (this._buffer == this._body || this._state > 0) {
            this._buffer.compact();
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
            if (e instanceof EofException) {
                throw e;
            }
            throw new EofException(e);
        }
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
        Buffer buffer = this._body;
        if (buffer != null && !buffer.hasContent() && this._body.markIndex() == -1 && this._buffers != null) {
            if (this._buffer == this._body) {
                this._buffer = this._header;
            }
            Buffers buffers = this._buffers;
            if (buffers != null) {
                buffers.returnBuffer(this._body);
            }
            this._body = null;
        }
        Buffer buffer2 = this._header;
        if (buffer2 != null && !buffer2.hasContent() && this._header.markIndex() == -1 && this._buffers != null) {
            if (this._buffer == this._header) {
                this._buffer = null;
            }
            this._buffers.returnBuffer(this._header);
            this._header = null;
        }
    }

    public void setState(int i) {
        this._state = i;
        this._contentLength = -3L;
    }

    public String toString(Buffer buffer) {
        return "state=" + this._state + " length=" + this._length + " buf=" + buffer.hashCode();
    }

    public String toString() {
        return String.format("%s{s=%d,l=%d,c=%d}", HttpParser.class.getSimpleName(), Integer.valueOf(this._state), Integer.valueOf(this._length), Long.valueOf(this._contentLength));
    }

    public Buffer getHeaderBuffer() {
        if (this._header == null) {
            this._header = this._buffers.getHeader();
            this._tok0.update(this._header);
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
        if (this._contentView.length() > 0) {
            return this._contentView;
        }
        if (getState() <= 0 || isState(7)) {
            return null;
        }
        try {
            parseNext();
            while (this._contentView.length() == 0 && !isState(0) && !isState(7) && this._endp != null && this._endp.isOpen()) {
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
            if (this._contentView.length() > 0) {
                return this._contentView;
            }
            return null;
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
        if (!this._endp.isBlocking()) {
            parseNext();
            View view2 = this._contentView;
            if (view2 == null) {
                return 0;
            }
            return view2.length();
        } else if (this._state <= 0) {
            return 0;
        } else {
            EndPoint endPoint = this._endp;
            return (!(endPoint instanceof StreamEndPoint) || ((StreamEndPoint) endPoint).getInputStream().available() <= 0) ? 0 : 1;
        }
    }
}
