package org.apache.mina.filter.codec.textline;

import com.zhihu.matisse.filter.Filter;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.core.session.AttributeKey;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.filter.codec.ProtocolEncoderAdapter;
import org.apache.mina.filter.codec.ProtocolEncoderOutput;

/* loaded from: classes2.dex */
public class TextLineEncoder extends ProtocolEncoderAdapter {
    private static final AttributeKey ENCODER = new AttributeKey(TextLineEncoder.class, "encoder");
    private final Charset charset;
    private final LineDelimiter delimiter;
    private int maxLineLength;

    public void dispose() throws Exception {
    }

    public TextLineEncoder() {
        this(Charset.defaultCharset(), LineDelimiter.UNIX);
    }

    public TextLineEncoder(String str) {
        this(new LineDelimiter(str));
    }

    public TextLineEncoder(LineDelimiter lineDelimiter) {
        this(Charset.defaultCharset(), lineDelimiter);
    }

    public TextLineEncoder(Charset charset) {
        this(charset, LineDelimiter.UNIX);
    }

    public TextLineEncoder(Charset charset, String str) {
        this(charset, new LineDelimiter(str));
    }

    public TextLineEncoder(Charset charset, LineDelimiter lineDelimiter) {
        this.maxLineLength = Filter.MAX;
        if (charset == null) {
            throw new IllegalArgumentException("charset");
        } else if (lineDelimiter == null) {
            throw new IllegalArgumentException("delimiter");
        } else if (!LineDelimiter.AUTO.equals(lineDelimiter)) {
            this.charset = charset;
            this.delimiter = lineDelimiter;
        } else {
            throw new IllegalArgumentException("AUTO delimiter is not allowed for encoder.");
        }
    }

    public int getMaxLineLength() {
        return this.maxLineLength;
    }

    public void setMaxLineLength(int i) {
        if (i > 0) {
            this.maxLineLength = i;
            return;
        }
        throw new IllegalArgumentException("maxLineLength: " + i);
    }

    @Override // org.apache.mina.filter.codec.ProtocolEncoder
    public void encode(IoSession ioSession, Object obj, ProtocolEncoderOutput protocolEncoderOutput) throws Exception {
        CharsetEncoder charsetEncoder = (CharsetEncoder) ioSession.getAttribute(ENCODER);
        if (charsetEncoder == null) {
            charsetEncoder = this.charset.newEncoder();
            ioSession.setAttribute(ENCODER, charsetEncoder);
        }
        String obj2 = obj == null ? "" : obj.toString();
        IoBuffer autoExpand = IoBuffer.allocate(obj2.length()).setAutoExpand(true);
        autoExpand.putString(obj2, charsetEncoder);
        if (autoExpand.position() <= this.maxLineLength) {
            autoExpand.putString(this.delimiter.getValue(), charsetEncoder);
            autoExpand.flip();
            protocolEncoderOutput.write(autoExpand);
            return;
        }
        throw new IllegalArgumentException("Line length: " + autoExpand.position());
    }
}
