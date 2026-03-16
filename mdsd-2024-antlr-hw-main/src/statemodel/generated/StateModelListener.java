// Generated from C:/Users/86187/Desktop/StateModel/mdsd-2024-antlr-hw-main/src/statemodel/StateModel.g4 by ANTLR 4.13.2
package statemodel.generated;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link StateModelParser}.
 */
public interface StateModelListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link StateModelParser#model}.
	 * @param ctx the parse tree
	 */
	void enterModel(StateModelParser.ModelContext ctx);
	/**
	 * Exit a parse tree produced by {@link StateModelParser#model}.
	 * @param ctx the parse tree
	 */
	void exitModel(StateModelParser.ModelContext ctx);
	/**
	 * Enter a parse tree produced by {@link StateModelParser#statesBlock}.
	 * @param ctx the parse tree
	 */
	void enterStatesBlock(StateModelParser.StatesBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link StateModelParser#statesBlock}.
	 * @param ctx the parse tree
	 */
	void exitStatesBlock(StateModelParser.StatesBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link StateModelParser#stateDef}.
	 * @param ctx the parse tree
	 */
	void enterStateDef(StateModelParser.StateDefContext ctx);
	/**
	 * Exit a parse tree produced by {@link StateModelParser#stateDef}.
	 * @param ctx the parse tree
	 */
	void exitStateDef(StateModelParser.StateDefContext ctx);
	/**
	 * Enter a parse tree produced by {@link StateModelParser#transitionsBlock}.
	 * @param ctx the parse tree
	 */
	void enterTransitionsBlock(StateModelParser.TransitionsBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link StateModelParser#transitionsBlock}.
	 * @param ctx the parse tree
	 */
	void exitTransitionsBlock(StateModelParser.TransitionsBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link StateModelParser#schemeDef}.
	 * @param ctx the parse tree
	 */
	void enterSchemeDef(StateModelParser.SchemeDefContext ctx);
	/**
	 * Exit a parse tree produced by {@link StateModelParser#schemeDef}.
	 * @param ctx the parse tree
	 */
	void exitSchemeDef(StateModelParser.SchemeDefContext ctx);
	/**
	 * Enter a parse tree produced by {@link StateModelParser#transitionDef}.
	 * @param ctx the parse tree
	 */
	void enterTransitionDef(StateModelParser.TransitionDefContext ctx);
	/**
	 * Exit a parse tree produced by {@link StateModelParser#transitionDef}.
	 * @param ctx the parse tree
	 */
	void exitTransitionDef(StateModelParser.TransitionDefContext ctx);
}