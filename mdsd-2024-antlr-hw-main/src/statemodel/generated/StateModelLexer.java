// Generated from C:/Users/86187/Desktop/StateModel/mdsd-2024-antlr-hw-main/src/statemodel/StateModel.g4 by ANTLR 4.13.2
package statemodel.generated;
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class StateModelLexer extends Lexer {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, T__6=7, T__7=8, T__8=9, 
		T__9=10, T__10=11, STATE_ID=12, ID=13, WS=14, LINE_COMMENT=15;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"T__0", "T__1", "T__2", "T__3", "T__4", "T__5", "T__6", "T__7", "T__8", 
			"T__9", "T__10", "STATE_ID", "ID", "WS", "LINE_COMMENT"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'states'", "'{'", "'}'", "'initial'", "','", "'error'", "'transitions'", 
			"'trans'", "'normal'", "':'", "'->'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null, 
			"STATE_ID", "ID", "WS", "LINE_COMMENT"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}


	public StateModelLexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "StateModel.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public String[] getChannelNames() { return channelNames; }

	@Override
	public String[] getModeNames() { return modeNames; }

	@Override
	public ATN getATN() { return _ATN; }

	public static final String _serializedATN =
		"\u0004\u0000\u000fx\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002\u0001"+
		"\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004"+
		"\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007"+
		"\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b"+
		"\u0007\u000b\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b"+
		"\u0001\b\u0001\b\u0001\t\u0001\t\u0001\n\u0001\n\u0001\n\u0001\u000b\u0001"+
		"\u000b\u0005\u000b[\b\u000b\n\u000b\f\u000b^\t\u000b\u0001\f\u0001\f\u0005"+
		"\fb\b\f\n\f\f\fe\t\f\u0001\r\u0004\rh\b\r\u000b\r\f\ri\u0001\r\u0001\r"+
		"\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0005\u000er\b\u000e"+
		"\n\u000e\f\u000eu\t\u000e\u0001\u000e\u0001\u000e\u0000\u0000\u000f\u0001"+
		"\u0001\u0003\u0002\u0005\u0003\u0007\u0004\t\u0005\u000b\u0006\r\u0007"+
		"\u000f\b\u0011\t\u0013\n\u0015\u000b\u0017\f\u0019\r\u001b\u000e\u001d"+
		"\u000f\u0001\u0000\u0006\u0001\u0000AZ\u0002\u000009AZ\u0001\u0000az\u0002"+
		"\u000009az\u0003\u0000\t\n\r\r  \u0002\u0000\n\n\r\r{\u0000\u0001\u0001"+
		"\u0000\u0000\u0000\u0000\u0003\u0001\u0000\u0000\u0000\u0000\u0005\u0001"+
		"\u0000\u0000\u0000\u0000\u0007\u0001\u0000\u0000\u0000\u0000\t\u0001\u0000"+
		"\u0000\u0000\u0000\u000b\u0001\u0000\u0000\u0000\u0000\r\u0001\u0000\u0000"+
		"\u0000\u0000\u000f\u0001\u0000\u0000\u0000\u0000\u0011\u0001\u0000\u0000"+
		"\u0000\u0000\u0013\u0001\u0000\u0000\u0000\u0000\u0015\u0001\u0000\u0000"+
		"\u0000\u0000\u0017\u0001\u0000\u0000\u0000\u0000\u0019\u0001\u0000\u0000"+
		"\u0000\u0000\u001b\u0001\u0000\u0000\u0000\u0000\u001d\u0001\u0000\u0000"+
		"\u0000\u0001\u001f\u0001\u0000\u0000\u0000\u0003&\u0001\u0000\u0000\u0000"+
		"\u0005(\u0001\u0000\u0000\u0000\u0007*\u0001\u0000\u0000\u0000\t2\u0001"+
		"\u0000\u0000\u0000\u000b4\u0001\u0000\u0000\u0000\r:\u0001\u0000\u0000"+
		"\u0000\u000fF\u0001\u0000\u0000\u0000\u0011L\u0001\u0000\u0000\u0000\u0013"+
		"S\u0001\u0000\u0000\u0000\u0015U\u0001\u0000\u0000\u0000\u0017X\u0001"+
		"\u0000\u0000\u0000\u0019_\u0001\u0000\u0000\u0000\u001bg\u0001\u0000\u0000"+
		"\u0000\u001dm\u0001\u0000\u0000\u0000\u001f \u0005s\u0000\u0000 !\u0005"+
		"t\u0000\u0000!\"\u0005a\u0000\u0000\"#\u0005t\u0000\u0000#$\u0005e\u0000"+
		"\u0000$%\u0005s\u0000\u0000%\u0002\u0001\u0000\u0000\u0000&\'\u0005{\u0000"+
		"\u0000\'\u0004\u0001\u0000\u0000\u0000()\u0005}\u0000\u0000)\u0006\u0001"+
		"\u0000\u0000\u0000*+\u0005i\u0000\u0000+,\u0005n\u0000\u0000,-\u0005i"+
		"\u0000\u0000-.\u0005t\u0000\u0000./\u0005i\u0000\u0000/0\u0005a\u0000"+
		"\u000001\u0005l\u0000\u00001\b\u0001\u0000\u0000\u000023\u0005,\u0000"+
		"\u00003\n\u0001\u0000\u0000\u000045\u0005e\u0000\u000056\u0005r\u0000"+
		"\u000067\u0005r\u0000\u000078\u0005o\u0000\u000089\u0005r\u0000\u0000"+
		"9\f\u0001\u0000\u0000\u0000:;\u0005t\u0000\u0000;<\u0005r\u0000\u0000"+
		"<=\u0005a\u0000\u0000=>\u0005n\u0000\u0000>?\u0005s\u0000\u0000?@\u0005"+
		"i\u0000\u0000@A\u0005t\u0000\u0000AB\u0005i\u0000\u0000BC\u0005o\u0000"+
		"\u0000CD\u0005n\u0000\u0000DE\u0005s\u0000\u0000E\u000e\u0001\u0000\u0000"+
		"\u0000FG\u0005t\u0000\u0000GH\u0005r\u0000\u0000HI\u0005a\u0000\u0000"+
		"IJ\u0005n\u0000\u0000JK\u0005s\u0000\u0000K\u0010\u0001\u0000\u0000\u0000"+
		"LM\u0005n\u0000\u0000MN\u0005o\u0000\u0000NO\u0005r\u0000\u0000OP\u0005"+
		"m\u0000\u0000PQ\u0005a\u0000\u0000QR\u0005l\u0000\u0000R\u0012\u0001\u0000"+
		"\u0000\u0000ST\u0005:\u0000\u0000T\u0014\u0001\u0000\u0000\u0000UV\u0005"+
		"-\u0000\u0000VW\u0005>\u0000\u0000W\u0016\u0001\u0000\u0000\u0000X\\\u0007"+
		"\u0000\u0000\u0000Y[\u0007\u0001\u0000\u0000ZY\u0001\u0000\u0000\u0000"+
		"[^\u0001\u0000\u0000\u0000\\Z\u0001\u0000\u0000\u0000\\]\u0001\u0000\u0000"+
		"\u0000]\u0018\u0001\u0000\u0000\u0000^\\\u0001\u0000\u0000\u0000_c\u0007"+
		"\u0002\u0000\u0000`b\u0007\u0003\u0000\u0000a`\u0001\u0000\u0000\u0000"+
		"be\u0001\u0000\u0000\u0000ca\u0001\u0000\u0000\u0000cd\u0001\u0000\u0000"+
		"\u0000d\u001a\u0001\u0000\u0000\u0000ec\u0001\u0000\u0000\u0000fh\u0007"+
		"\u0004\u0000\u0000gf\u0001\u0000\u0000\u0000hi\u0001\u0000\u0000\u0000"+
		"ig\u0001\u0000\u0000\u0000ij\u0001\u0000\u0000\u0000jk\u0001\u0000\u0000"+
		"\u0000kl\u0006\r\u0000\u0000l\u001c\u0001\u0000\u0000\u0000mn\u0005/\u0000"+
		"\u0000no\u0005/\u0000\u0000os\u0001\u0000\u0000\u0000pr\b\u0005\u0000"+
		"\u0000qp\u0001\u0000\u0000\u0000ru\u0001\u0000\u0000\u0000sq\u0001\u0000"+
		"\u0000\u0000st\u0001\u0000\u0000\u0000tv\u0001\u0000\u0000\u0000us\u0001"+
		"\u0000\u0000\u0000vw\u0006\u000e\u0000\u0000w\u001e\u0001\u0000\u0000"+
		"\u0000\u0005\u0000\\cis\u0001\u0006\u0000\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}