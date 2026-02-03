class Pattern{
        public static void main(String[] args){
                int R=4;
                for(int i=1;i<=R;i++){
			int num=R;
                        for(int j=1;j<=i;j++){
                                System.out.print(num + "  ");
				num--;
                        }
                        System.out.println();
                }
        }
}
