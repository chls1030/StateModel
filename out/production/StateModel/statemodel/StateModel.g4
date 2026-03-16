grammar StateModel;

// 1. 整体结构
model : statesBlock transitionsBlock EOF ;

// 2. 状态块
statesBlock : 'states' '{' stateDef* '}' ;
stateDef : (isInitial='initial')? name=STATE_ID '{' (labels+=ID (',' labels+=ID)*)? '}' (isError='error')? ;

// 3. 转换块
transitionsBlock : 'transitions' '{' (schemeDef | transitionDef)* '}' ;
schemeDef : 'trans' type=('normal' | 'error') name=ID ;
transitionDef : schemeName=ID ':' fromState=STATE_ID '->' toState=STATE_ID ;

// --- 单词规则 ---

// 状态名：大写字母开头
STATE_ID : [A-Z] [A-Z0-9]* ;

// 通用名字（标签、转换名）：小写字母开头
ID : [a-z] [a-z0-9]* ;

WS : [ \t\r\n]+ -> skip ;
LINE_COMMENT : '//' ~[\r\n]* -> skip ;
